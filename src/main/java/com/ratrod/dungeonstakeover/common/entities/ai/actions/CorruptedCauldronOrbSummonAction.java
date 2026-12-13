package com.ratrod.dungeonstakeover.common.entities.ai.actions;

import com.ratrod.dungeonstakeover.api.action.ManagedAction;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.misc.MobSummon;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.util.MinionUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CorruptedCauldronOrbSummonAction extends ManagedAction<CorruptedCauldron> {
    private int nextSummonTick = 100;
    private int summonCount;
    private int summoned;

    public CorruptedCauldronOrbSummonAction(CorruptedCauldron pHost) {
        super(pHost);
    }

    @Override
    public boolean canStart() {
        LivingEntity target = this.findTarget();

        if (target == null || this.host.tickCount < this.nextSummonTick) {
            return false;
        }

        double followRange = this.host.getAttributeValue(Attributes.FOLLOW_RANGE);

        return this.host.distanceToSqr(target) <= followRange * followRange;
    }

    @Override
    public void onStart() {
        this.timer = 0;
        this.summoned = 0;
        int minOrbs = DTConfigManager.COMMON.corruptedCauldronMobSummonMin.get();
        int maxOrbs = Math.max(minOrbs, DTConfigManager.COMMON.corruptedCauldronMobSummonMax.get());

        this.summonCount = Mth.nextInt(this.host.getRandom(), minOrbs, maxOrbs);
    }

    @Override
    public boolean onTick() {
        this.timer++;

        if (this.summoned < this.summonCount && this.timer >= 30 && (this.timer - 30) % 10 == 0) {
            this.summonOrb();
        }

        return this.timer < 30 + this.summonCount * 10 + 38;
    }

    @Override
    public void onStop() {
        this.nextSummonTick = this.host.tickCount + 1200;
    }

    private void summonOrb() {
        MobSummon.create(this.host.level(), this.host)
                .at(this.findSpawnPos())
                .entry(EntityType.ZOMBIE, 30)
                .entry(EntityType.HUSK, 25)
                .entry(EntityType.CHICKEN, 20, this::makeChickenJockey)
                .entry(EntityType.VINDICATOR, 5)
                .spawn();

        this.summoned++;
    }

    private void makeChickenJockey(Mob pMob) {
        if (!(pMob instanceof Chicken chicken) || !(chicken.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        Zombie rider = EntityType.ZOMBIE.create(serverLevel);

        if (rider == null) {
            return;
        }

        rider.moveTo(chicken.getX(), chicken.getY(), chicken.getZ(), chicken.getYRot(), 0.0F);
        rider.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(chicken.blockPosition()), MobSpawnType.MOB_SUMMONED, new Zombie.ZombieGroupData(true, false), null);
        rider.setPersistenceRequired();
        MinionUtil.setMinionOwner(rider, this.host);

        LivingEntity target = this.host.getTarget();

        if (target != null) {
            rider.setTarget(target);
        }

        chicken.setChickenJockey(true);
        rider.startRiding(chicken, true);
    }

    private Vec3 findSpawnPos() {
        Vec3 spawnPos = LandRandomPos.getPos(this.host, 8, 4);

        return spawnPos != null ? spawnPos : this.host.position();
    }

    private @Nullable LivingEntity findTarget() {
        LivingEntity target = this.host.getTarget();

        if (target == null || !target.isAlive()) {
            return null;
        }

        return target;
    }
}

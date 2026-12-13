package com.ratrod.dungeonstakeover.common.entities.ai.actions;

import com.ratrod.dungeonstakeover.api.action.ManagedAction;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CorruptedCauldronConjureAction extends ManagedAction<CorruptedCauldron> {
    private int nextSummonTick = 40;
    private int summonedSlimes;
    private @Nullable LivingEntity target;

    public CorruptedCauldronConjureAction(CorruptedCauldron pHost) {
        super(pHost);
    }

    @Override
    public boolean canStart() {
        return this.host.tickCount >= this.nextSummonTick && this.findTarget() != null;
    }

    @Override
    public void onStart() {
        this.timer = 0;
        this.summonedSlimes = 0;
        this.target = this.findTarget();

        this.host.strongAttackAnimation.start();
    }

    @Override
    public boolean onTick() {
        this.timer++;

        if (this.timer == 45) {
            this.host.playSound(DTSoundEvents.CORRUPTED_CAULDRON_SPIN_ATTACK.value(), 3.0f, 0.8f + this.host.getRandom().nextFloat() * 0.4f);
            this.discardSlimes();
        }

        if (this.summonedSlimes < DTConfigManager.COMMON.corruptedCauldronSlimeCount.get() && this.timer >= 45 && (this.timer - 45) % 3 == 0) {
            this.summonSlime();
        }

        return this.timer < 85;
    }

    @Override
    public void onStop() {
        this.host.strongAttackAnimation.stop();
        this.nextSummonTick = this.host.tickCount + 200;
        this.target = null;
    }

    private void summonSlime() {
        ConjuredSlime slime = DTEntityTypes.CONJURED_SLIME.value().create(this.host.level());

        if (slime == null) {
            return;
        }

        Vec3 spawnPos = this.findSpawnPos();

        slime.moveTo(this.host.getX(), this.host.getY(), this.host.getZ());
        slime.setOwner(this.host);
        launch(slime, spawnPos);
        this.host.level().addFreshEntity(slime);
        this.summonedSlimes++;
    }

    private static void launch(LivingEntity pEntity, Vec3 pTargetPos) {
        double velocity = pEntity.getRandom().nextBoolean() ? 3.0 : 1.5;
        Vec3 initialPos = pEntity.position().add(new Vec3(0.5, pEntity.getBbHeight() - 1.0, 0.0).yRot(-pEntity.yBodyRot));
        Vec3 overshootPos = pTargetPos.add(pTargetPos.subtract(pEntity.position()).normalize().scale(3.85));

        double deltaX = overshootPos.x - initialPos.x;
        double deltaY = overshootPos.y - initialPos.y;
        double deltaZ = overshootPos.z - initialPos.z;
        double horizontalDelta = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);

        pEntity.setPos(initialPos);
        shoot(pEntity, deltaX * 3.85, deltaY + horizontalDelta * 5.2314, deltaZ * 3.85, (float) velocity, 5.0F);
    }

    private static void shoot(Entity pEntity, double pXMovement, double pYMovement, double pZMovement, float pVelocity, float pInaccuracy) {
        RandomSource random = pEntity.level().getRandom();
        Vec3 movement = new Vec3(pXMovement, pYMovement, pZMovement).normalize()
                .add(random.nextGaussian() * 0.0172275 * pInaccuracy, random.nextGaussian() * 0.0172275 * pInaccuracy, random.nextGaussian() * 0.0172275 * pInaccuracy)
                .scale(pVelocity);

        pEntity.setDeltaMovement(movement);
        pEntity.setYRot((float) (Mth.atan2(movement.z, movement.x) * Mth.RAD_TO_DEG));
        pEntity.setXRot((float) (Mth.atan2(movement.y, movement.horizontalDistance()) * Mth.RAD_TO_DEG));
        pEntity.yRotO = pEntity.getYRot();
        pEntity.xRotO = pEntity.getXRot();
    }

    private Vec3 findSpawnPos() {
        Vec3 spawnPos = null;

        if (this.target != null) {
            spawnPos = LandRandomPos.getPosTowards(this.host, 6, 4, this.target.position());
        }

        if (spawnPos == null) {
            spawnPos = LandRandomPos.getPos(this.host, 6, 4);
        }

        return spawnPos != null ? spawnPos : this.host.position();
    }

    private void discardSlimes() {
        List<ConjuredSlime> slimes = this.host.level().getEntitiesOfClass(ConjuredSlime.class, this.host.getBoundingBox().inflate(32.0));

        for (ConjuredSlime slime : slimes) {
            if (slime.getOwner() == this.host) {
                this.host.level().broadcastEntityEvent(slime, (byte) 60);
                slime.discard();
            }
        }
    }

    private @Nullable LivingEntity findTarget() {
        LivingEntity target = this.host.getTarget();

        if (target == null || !target.isAlive()) {
            return null;
        }

        return target;
    }
}

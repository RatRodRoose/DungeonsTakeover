package com.ratrod.dungeonstakeover.common.entities.ai.actions;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.api.action.ManagedAction;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.misc.ConjuredFire;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CorruptedCauldronFireBlastAction extends ManagedAction<CorruptedCauldron> {
    private int nextBlastTick = 60;

    public CorruptedCauldronFireBlastAction(CorruptedCauldron pHost) {
        super(pHost);
    }

    @Override
    public boolean canStart() {
        LivingEntity target = this.findTarget();

        return this.host.tickCount >= this.nextBlastTick && target != null && this.host.distanceToSqr(target) <= 100.0;
    }

    @Override
    public void onStart() {
        this.timer = 0;
        this.host.playSound(DTSoundEvents.CORRUPTED_CAULDRON_FIRE_CHARGE.value(), 3.0f, 0.8f + this.host.getRandom().nextFloat() * 0.4f);
        this.host.basicAnimation.start();
    }

    @Override
    public boolean onTick() {
        this.timer++;

        if (this.timer < 30) {
            if (this.timer % 3 == 0) {
                AAALevel.addParticle(this.host.level(), DTEffeks.CAULDRON_CHARGE.paced("cauldron_charge", this.host.getId(), this.timer, 3, 5).bindOnEntity(this.host));
            }

            return true;
        }

        this.fireBlast();

        return false;
    }

    @Override
    public void onStop() {
        this.host.basicAnimation.stop();
        this.nextBlastTick = this.host.tickCount + 300;
    }

    private void fireBlast() {
        BlockPos center = this.host.blockPosition();

        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (Math.abs(x) == 2 || Math.abs(z) == 2) {
                    this.spawnFire(center.offset(x, 0, z));
                }
            }
        }

        for (int i = -1; i <= 1; i += 2) {
            this.spawnFire(center.offset(i * 3, 0, 0));
            this.spawnFire(center.offset(0, 0, i * 3));
        }

        this.host.playSound(DTSoundEvents.CORRUPTED_CAULDRON_ATTACK.value(), 5.0f, 0.8f + this.host.getRandom().nextFloat() * 0.4f);
        this.host.playSound(DTSoundEvents.CORRUPTED_CAULDRON_FIRE_BLAST.value(), 5.0f, 0.8f + this.host.getRandom().nextFloat() * 0.4f);
        AAALevel.addParticle(this.host.level(), DTEffeks.CAULDRON_FIRE_BLAST.clone().scale(0.5F).position(this.host.getBoundingBox().getCenter()));
    }

    private void spawnFire(BlockPos pPos) {
        this.host.level().addFreshEntity(new ConjuredFire(this.host.level(), Vec3.atBottomCenterOf(pPos), this.host));
    }

    private @Nullable LivingEntity findTarget() {
        LivingEntity target = this.host.getTarget();

        if (target == null || !target.isAlive()) {
            return null;
        }

        return target;
    }
}

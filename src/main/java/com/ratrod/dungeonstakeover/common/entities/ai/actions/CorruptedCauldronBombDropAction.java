package com.ratrod.dungeonstakeover.common.entities.ai.actions;

import com.ratrod.dungeonstakeover.api.action.ManagedAction;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.projectile.AcidBomb;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CorruptedCauldronBombDropAction extends ManagedAction<CorruptedCauldron> {
    private int nextBombDropTick = 100;
    private int bombsDropped;

    public CorruptedCauldronBombDropAction(CorruptedCauldron pHost) {
        super(pHost);
    }

    @Override
    public boolean canStart() {
        LivingEntity target = this.findTarget();

        if (target == null || this.host.tickCount < this.nextBombDropTick) {
            return false;
        }

        double followRange = this.host.getAttributeValue(Attributes.FOLLOW_RANGE);

        return this.host.distanceToSqr(target) <= followRange * followRange;
    }

    @Override
    public void onStart() {
        this.timer = 0;
        this.bombsDropped = 0;
    }

    @Override
    public boolean onTick() {
        this.timer++;

        if (this.timer >= 24 && (this.timer - 24) % 13 == 0) {
            if (this.bombsDropped >= DTConfigManager.COMMON.corruptedCauldronBombCount.get() || !this.shootBomb()) {
                return false;
            }

            this.bombsDropped++;
        }

        return true;
    }

    @Override
    public void onStop() {
        this.host.shootAnimation.stop();
        this.nextBombDropTick = this.host.tickCount + 200;
    }

    private boolean shootBomb() {
        LivingEntity target = this.findTarget();

        if (target == null) {
            return false;
        }

        AcidBomb bomb = DTEntityTypes.ACID_BOMB.value().create(this.host.level());

        if (bomb == null) {
            return true;
        }

        bomb.setOwner(this.host);

        Vec3 launchPos = this.host.position().add(new Vec3(0.5D, this.host.getBbHeight() - 1.545D, 0.0D).yRot(-this.host.yBodyRot));
        Vec3 delta = target.position().subtract(launchPos);
        double halfGravity = 0.02D;
        double horizontalDistance = Math.max(delta.horizontalDistance(), 0.5D);
        double arc = Math.max(Math.tan(Math.toRadians(60.0D)) * horizontalDistance - delta.y, 0.25D);
        double flightTicks = (Math.sqrt(halfGravity * halfGravity + 0.08D * arc) - halfGravity) / 0.04D;
        double horizontalSpeed = horizontalDistance / flightTicks;
        Vec3 movement = new Vec3(delta.x, 0.0D, delta.z).normalize().scale(horizontalSpeed).add(0.0D, Math.tan(Math.toRadians(60.0D)) * horizontalSpeed, 0.0D);

        bomb.moveTo(launchPos.x, launchPos.y, launchPos.z, (float) (Mth.atan2(movement.z, movement.x) * Mth.RAD_TO_DEG), (float) (Mth.atan2(movement.y, movement.horizontalDistance()) * Mth.RAD_TO_DEG));
        bomb.setDeltaMovement(movement);
        this.host.level().addFreshEntity(bomb);

        this.host.playSound(DTSoundEvents.CORRUPTED_CAULDRON_ATTACK.value(), 5.0f, 0.8f + this.host.getRandom().nextFloat() * 0.4f);
        this.host.shootAnimation.stop();
        this.host.shootAnimation.start();

        return true;
    }

    private @Nullable LivingEntity findTarget() {
        LivingEntity target = this.host.getTarget();

        if (target == null || !target.isAlive()) {
            return null;
        }

        return target;
    }
}

package com.ratrod.dungeonstakeover.common.entities.ai.actions;

import com.ratrod.dungeonstakeover.api.action.ManagedAction;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.common.entities.projectile.ConjuredBall;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

public class ConjuredSlimeShootAction extends ManagedAction<ConjuredSlime> {
    private int nextShotTick = 4;
    private LivingEntity target;
    private boolean aimed;

    public ConjuredSlimeShootAction(ConjuredSlime pHost) {
        super(pHost);
    }

    @Override
    public boolean canStart() {
        return this.host.onGround() && this.host.tickCount >= this.nextShotTick && this.findTarget() != null;
    }

    @Override
    public void onStart() {
        this.timer = 0;
        this.aimed = false;
        this.target = this.findTarget();
        this.host.playSound(DTSoundEvents.CONJURED_SHOOT.value(), 1.0F, (this.host.random().nextFloat() - this.host.random().nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    public boolean onTick() {
        this.timer++;

        if (this.target == null || !this.target.isAlive()) {
            this.scheduleNextShot();
            return false;
        }

        this.host.faceTarget(this.target);

        if (!this.aimed) {
            if (!this.host.isFacing(this.target, 1.0F)) {
                return true;
            }

            this.aimed = true;
            this.timer = 0;
            this.host.shootAnimation.forceStart();
        }

        if (this.timer == 6 && this.host.onGround()) {
            this.shoot();
        }

        if (this.timer > 10) {
            this.scheduleNextShot();
            return false;
        }

        return true;
    }

    @Override
    public void onStop() {
        this.target = null;
    }

    private void shoot() {
        ConjuredBall ball = new ConjuredBall(DTEntityTypes.CONJURED_BALL.value(), this.host.level());
        double spawnY = this.host.getY() + 0.5D;
        double deltaX = this.target.getX() - this.host.getX();
        double deltaY = this.target.getEyeY() - spawnY;
        double deltaZ = this.target.getZ() - this.host.getZ();

        ball.handleInitialMovement(this.host, 0.5D, deltaX, deltaY, deltaZ);
        this.host.level().addFreshEntity(ball);
    }

    private void scheduleNextShot() {
        this.nextShotTick = this.host.tickCount + 40 + this.host.random().nextInt(20);
        this.target = null;
    }

    private @Nullable LivingEntity findTarget() {
        LivingEntity target = this.host.getTarget();

        if (target == null || !target.isAlive()) {
            return null;
        }

        return target;
    }
}

package com.ratrod.dungeonstakeover.common.entities.ai.goals;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.function.Supplier;

public class FollowOwnerTargetGoal extends TargetGoal {
    private final Supplier<@Nullable LivingEntity> ownerGetter;
    private final TargetingConditions targeting;

    public FollowOwnerTargetGoal(Mob pMob, Supplier<@Nullable LivingEntity> pOwnerGetter) {
        super(pMob, false);

        this.ownerGetter = pOwnerGetter;
        this.targeting = TargetingConditions.forCombat().ignoreLineOfSight().range(this.getFollowDistance());
        this.setFlags(EnumSet.of(Goal.Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        LivingEntity ownerTarget = this.getOwnerTarget();

        return ownerTarget != null && ownerTarget != this.mob.getTarget() && this.canAttack(ownerTarget, this.targeting);
    }

    @Override
    public boolean canContinueToUse() {
        return this.getOwnerTarget() == this.mob.getTarget() && super.canContinueToUse();
    }

    @Override
    public void start() {
        this.mob.setTarget(this.getOwnerTarget());
        this.targetMob = this.mob.getTarget();

        super.start();
    }

    private @Nullable LivingEntity getOwnerTarget() {
        LivingEntity owner = this.ownerGetter.get();

        if (owner instanceof Mob mob) {
            return mob.getTarget();
        }

        return null;
    }
}

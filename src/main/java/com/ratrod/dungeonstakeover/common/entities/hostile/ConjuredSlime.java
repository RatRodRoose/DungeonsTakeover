package com.ratrod.dungeonstakeover.common.entities.hostile;

import com.ratrod.dungeonstakeover.api.action.ActionManager;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationManager;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimation;
import com.ratrod.dungeonstakeover.client.animations.hostile.ConjuredSlimeAnimations;
import com.ratrod.dungeonstakeover.common.entities.DTEntity;
import com.ratrod.dungeonstakeover.common.entities.DTMinion;
import com.ratrod.dungeonstakeover.common.entities.ai.actions.ConjuredSlimeShootAction;
import com.ratrod.dungeonstakeover.common.entities.ai.goals.FollowOwnerTargetGoal;
import com.ratrod.dungeonstakeover.common.entities.ai.goals.RetaliateTargetGoal;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public class ConjuredSlime extends Slime implements DTEntity<ConjuredSlime>, DTMinion {
    private final AnimationManager<ConjuredSlime> animationManager = new AnimationManager<>(this);

    public final ManagedAnimation idleAnimation = new ManagedAnimation(this, () -> () -> ConjuredSlimeAnimations.IDLE);
    public final ManagedAnimation shootAnimation = new ManagedAnimation(this, () -> () -> ConjuredSlimeAnimations.SHOOT);
    public final ManagedAnimation flyAnimation = new ManagedAnimation(this, () -> () -> ConjuredSlimeAnimations.FLY);
    public final ManagedAnimation landAnimation = new ManagedAnimation(this, () -> () -> ConjuredSlimeAnimations.LAND);

    private final ActionManager<ConjuredSlime> actionManager = new ActionManager<>(this);

    private boolean wasOnGround = true;
    private int jumpSoundCooldown;
    private LivingEntity owner;
    private UUID ownerUUID;

    public ConjuredSlime(EntityType<? extends ConjuredSlime> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);

        this.moveControl = new ConjuredSlimeMoveControl(this);
        this.actionManager.addAction(new ConjuredSlimeShootAction(this), 1);
    }

    @Override
    public List<ActionManager<ConjuredSlime>> getActionManagers() {
        return List.of(this.actionManager);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.ATTACK_DAMAGE, DTConfigManager.COMMON.conjuredSlimeAttackDamage.get())
                .add(Attributes.FOLLOW_RANGE, DTConfigManager.COMMON.conjuredSlimeFollowRange.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, DTConfigManager.COMMON.conjuredSlimeKnockbackResistance.get())
                .add(Attributes.MAX_HEALTH, DTConfigManager.COMMON.conjuredSlimeMaxHealth.get());
    }

    @Override
    public AnimationManager<ConjuredSlime> getAnimationManager() {
        return this.animationManager;
    }

    @Override
    public boolean isAlliedTo(Entity pEntity) {
        return pEntity instanceof CorruptedCauldron || pEntity instanceof ConjuredSlime || super.isAlliedTo(pEntity);
    }

    @Override
    public boolean canAttack(LivingEntity pTarget) {
        return !this.isAlliedTo(pTarget) && super.canAttack(pTarget);
    }

    public void setOwner(@Nullable LivingEntity pOwner) {
        this.owner = pOwner;
        this.ownerUUID = pOwner == null ? null : pOwner.getUUID();
    }

    public @Nullable LivingEntity getOwner() {
        if (this.owner == null && this.ownerUUID != null) {
            if (this.level() instanceof ServerLevel serverLevel) {
                Entity entity = serverLevel.getEntity(this.ownerUUID);

                if (entity instanceof LivingEntity livingEntity) {
                    this.owner = livingEntity;
                }
            }
        }

        return this.owner;
    }

    @Override
    public @Nullable LivingEntity getMinionOwner() {
        return this.getOwner();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);

        if (this.ownerUUID != null) {
            pCompound.putUUID("Owner", this.ownerUUID);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);

        if (pCompound.hasUUID("Owner")) {
            this.ownerUUID = pCompound.getUUID("Owner");
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 0.0F));
        this.targetSelector.addGoal(1, new FollowOwnerTargetGoal(this, this::getOwner));
        this.targetSelector.addGoal(2, new RetaliateTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, (pTarget) -> Math.abs(pTarget.getY() - this.getY()) <= (double)4.0F));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));

    }

    @Override
    protected float tickHeadTurn(float pYRot, float pAnimStep) {
        this.yHeadRot = this.getYRot();
        this.yBodyRot = this.getYRot();

        return pAnimStep;
    }

    private void updateLookTarget() {
        LivingEntity target = this.getTarget();

        if (target != null) {
            this.faceTarget(target);
        }
    }

    public void faceTarget(LivingEntity pTarget) {
        this.setYRot(Mth.approachDegrees(this.getYRot(), this.getYawTowards(pTarget), 30.0F));
    }

    public boolean isFacing(LivingEntity pTarget, float pTolerance) {
        return Math.abs(Mth.wrapDegrees(this.getYawTowards(pTarget) - this.getYRot())) <= pTolerance;
    }

    private float getYawTowards(LivingEntity pTarget) {
        double deltaX = pTarget.getX() - this.getX();
        double deltaZ = pTarget.getZ() - this.getZ();

        return (float) (Mth.atan2(deltaZ, deltaX) * (180.0 / Math.PI)) - 90.0F;
    }

    @Override
    public void setSize(int pSize, boolean pResetHealth) {
        super.setSize(pSize, pResetHealth);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(DTConfigManager.COMMON.conjuredSlimeMaxHealth.get());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(DTConfigManager.COMMON.conjuredSlimeAttackDamage.get());

        if (pResetHealth) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pSpawnType, SpawnGroupData pSpawnGroupData) {
        SpawnGroupData spawnGroupData = super.finalizeSpawn(pLevel, pDifficulty, pSpawnType, pSpawnGroupData);
        this.setSize(1, true);
        return spawnGroupData;
    }

    @Override
    public boolean causeFallDamage(float pFallDistance, float pMultiplier, DamageSource pSource) {
        return false;
    }

    @Override
    protected ParticleOptions getParticleType() {
        return new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(DTItems.CONJURED_SLIME_BALL.get()));
    }

    @Override
    public void tick() {
        boolean onGround = this.onGround();
        boolean justLanded = onGround && !this.wasOnGround;
        boolean justTookOff = !onGround && this.wasOnGround;

        if (this.level().isClientSide()) {
            this.tickClientAnimations(justLanded, justTookOff, onGround);
        } else {
            this.tickServerAnimations(justLanded, justTookOff);
            this.actionManager.tick();

            if (!this.actionManager.isBusy()) {
                this.updateLookTarget();
            }
        }

        this.wasOnGround = onGround;

        super.tick();
    }

    protected void tickClientAnimations(boolean pLanded, boolean pFalling, boolean pOnGround) {
        if (pOnGround) {
            if (pLanded) {
                this.shootAnimation.stop();
            }

            if (!this.isMoving()) {
                this.idleAnimation.start();
            } else {
                this.idleAnimation.stop();
            }
        } else {
            this.idleAnimation.stop();

            if (pFalling) {
                this.shootAnimation.start();
            }
        }
    }

    protected void tickServerAnimations(boolean pLanded, boolean pFalling) {
        if (pLanded) {
            this.flyAnimation.stop();
            this.landAnimation.start();
            this.playLandingSound();
        } else if (pFalling) {
            this.landAnimation.stop();
            this.flyAnimation.start();
        }

        if (this.jumpSoundCooldown > 0) {
            this.jumpSoundCooldown--;
        }
    }

    private void playLandingSound() {
        float sizeFactor = this.isTiny() ? 1.4F : 0.8F;

        if (this.jumpSoundCooldown == 0 && this.random.nextFloat() < 0.4F) {
            this.jumpSoundCooldown = 10;
            this.playSound(this.getJumpSound(), this.getSoundVolume(), sizeFactor * ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F));
        }

        if (this.random.nextFloat() < 0.4F) {
            this.playSquishSound();
        }
    }

    protected void playSquishSound() {
        this.playSound(this.getSquishSound(), this.getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
    }

    @Override
    protected SoundEvent getSquishSound() {
        return this.isTiny() ? SoundEvents.SLIME_SQUISH_SMALL : SoundEvents.SLIME_SQUISH;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return this.isTiny() ? SoundEvents.SLIME_HURT_SMALL : SoundEvents.SLIME_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return this.isTiny() ? SoundEvents.SLIME_DEATH_SMALL : SoundEvents.SLIME_DEATH;
    }

    @Override
    protected SoundEvent getJumpSound() {
        return this.isTiny() ? SoundEvents.SLIME_JUMP_SMALL : SoundEvents.SLIME_JUMP;
    }

    public boolean isMoving() {
        double deltaX = this.getX() - this.xo;
        double deltaZ = this.getZ() - this.zo;

        return deltaX * deltaX + deltaZ * deltaZ >= 2.5000003E-7F;
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    protected boolean isDealsDamage() {
        return false;
    }

    @Override
    protected int getJumpDelay() {
        return this.random.nextInt(20) + 10;
    }

    public static class ConjuredSlimeMoveControl extends Slime.SlimeMoveControl {
        private final ConjuredSlime slime;

        public ConjuredSlimeMoveControl(ConjuredSlime pSlime) {
            super(pSlime);
            this.slime = pSlime;
        }

        @Override
        public void tick() {
            if (this.operation != Operation.MOVE_TO) {
                this.mob.setZza(0.0F);
            } else {
                this.operation = Operation.WAIT;
                if (this.mob.onGround()) {
                    this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                    if (this.jumpDelay-- <= 0) {
                        this.jumpDelay = this.slime.getJumpDelay();
                        this.slime.getJumpControl().jump();
                        if (this.slime.doPlayJumpSound()) {
                            float pitch = (this.slime.isTiny() ? 1.4F : 0.8F) * ((this.slime.getRandom().nextFloat() - this.slime.getRandom().nextFloat()) * 0.2F + 1.0F);
                            this.slime.playSound(this.slime.getJumpSound(), this.slime.getSoundVolume(), pitch);
                        }
                    } else {
                        this.slime.xxa = 0.0F;
                        this.slime.zza = 0.0F;
                        this.mob.setSpeed(0.0F);
                    }
                } else {
                    this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                }
            }
        }
    }
}

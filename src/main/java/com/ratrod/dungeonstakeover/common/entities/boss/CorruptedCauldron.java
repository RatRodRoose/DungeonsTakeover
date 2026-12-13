package com.ratrod.dungeonstakeover.common.entities.boss;

import com.ratrod.dungeonstakeover.api.action.ActionManager;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationManager;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimation;
import com.ratrod.dungeonstakeover.client.animations.boss.CorruptedCauldronAnimations;
import com.ratrod.dungeonstakeover.client.animations.boss.CorruptedCauldronIdleAnimations;
import com.ratrod.dungeonstakeover.common.entities.BossMusicTheme;
import com.ratrod.dungeonstakeover.common.entities.DTBossMusic;
import com.ratrod.dungeonstakeover.common.entities.DTEntity;
import com.ratrod.dungeonstakeover.common.entities.ai.actions.CorruptedCauldronBombDropAction;
import com.ratrod.dungeonstakeover.common.entities.ai.actions.CorruptedCauldronConjureAction;
import com.ratrod.dungeonstakeover.common.entities.ai.actions.CorruptedCauldronFireBlastAction;
import com.ratrod.dungeonstakeover.common.entities.ai.actions.CorruptedCauldronOrbSummonAction;
import com.ratrod.dungeonstakeover.common.entities.ai.controls.move.StaticMoveControl;
import com.ratrod.dungeonstakeover.common.entities.ai.controls.pathnav.StaticPathNavigation;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CorruptedCauldron extends Monster implements DTEntity<CorruptedCauldron>, DTBossMusic {
    public static final BossMusicTheme MUSIC_THEME = new BossMusicTheme(DTSoundEvents.CORRUPTED_CAULDRON_MUSIC_START, 1237, DTSoundEvents.CORRUPTED_CAULDRON_MUSIC_LOOP, DTSoundEvents.CORRUPTED_CAULDRON_MUSIC_END);
    private static final EntityDataAccessor<Float> DATA_ACTION_GLOW = SynchedEntityData.defineId(CorruptedCauldron.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> DATA_AGGROED = SynchedEntityData.defineId(CorruptedCauldron.class, EntityDataSerializers.BOOLEAN);


    private final AnimationManager<CorruptedCauldron> animationManager = new AnimationManager<>(this);
    private final ActionManager<CorruptedCauldron> actionManager = new ActionManager<>(this);
    private float actionGlowOld;
    private int clientDeathTick = -1;
    private final ServerBossEvent bossBar = new ServerBossEvent(this.getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS);

    public final ManagedAnimation idleAnimation = new ManagedAnimation(this, () -> () -> CorruptedCauldronIdleAnimations.IDLE);
    public final ManagedAnimation intenseIdleAnimation = new ManagedAnimation(this, () -> () -> CorruptedCauldronIdleAnimations.INTENSE_IDLE);
    public final ManagedAnimation strongAttackAnimation = new ManagedAnimation(this, () -> () -> CorruptedCauldronAnimations.STRONG_ATTACK);
    public final ManagedAnimation basicAnimation = new ManagedAnimation(this, () -> () -> CorruptedCauldronAnimations.BASIC);
    public final ManagedAnimation shootAnimation = new ManagedAnimation(this, () -> () -> CorruptedCauldronAnimations.SHOOT);
    public final ManagedAnimation deathAnimation = new ManagedAnimation(this, () -> () -> CorruptedCauldronAnimations.DEATH);

    public CorruptedCauldron(EntityType<? extends CorruptedCauldron> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);

        this.moveControl = new StaticMoveControl(this);

        this.actionManager.addAction(new CorruptedCauldronConjureAction(this), 1);
        this.actionManager.addAction(new CorruptedCauldronFireBlastAction(this), 1);
        this.actionManager.addAction(new CorruptedCauldronBombDropAction(this), 1);
        this.actionManager.addAction(new CorruptedCauldronOrbSummonAction(this), 1);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 0.0F));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
        super.defineSynchedData(pBuilder);

        pBuilder.define(DATA_ACTION_GLOW, 0.0F);
        pBuilder.define(DATA_AGGROED, false);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, DTConfigManager.COMMON.corruptedCauldronMaxHealth.get())
                .add(Attributes.ATTACK_DAMAGE, DTConfigManager.COMMON.corruptedCauldronAttackDamage.get())
                .add(Attributes.ARMOR, DTConfigManager.COMMON.corruptedCauldronArmor.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, DTConfigManager.COMMON.corruptedCauldronFollowRange.get());
    }

    public float getActionGlow(float pPartialTick) {
        return Mth.lerp(pPartialTick, this.actionGlowOld, this.getEntityData().get(DATA_ACTION_GLOW));
    }

    @Override
    public boolean isAggroed() {
        return this.getEntityData().get(DATA_AGGROED);
    }

    @Override
    public BossMusicTheme musicTheme() {
        return MUSIC_THEME;
    }

    @Override
    protected PathNavigation createNavigation(Level pLevel) {
        return new StaticPathNavigation(this, pLevel);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void push(Entity pEntity) {
    }

    @Override
    public void push(Vec3 pVec) {
    }

    @Override
    public void push(double pX, double pY, double pZ) {
    }

    @Override
    public void knockback(double pStrength, double pX, double pZ) {
    }

    @Override
    public boolean hasLineOfSight(Entity pEntity) {
        return distanceTo(pEntity) <= getAttributeValue(Attributes.FOLLOW_RANGE) && (super.hasLineOfSight(pEntity) || (Math.abs(pEntity.getY() - getY()) <= 8.0D));
    }

    @Override
    public void setDeltaMovement(Vec3 pDeltaMovement) {
        super.setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public void addDeltaMovement(Vec3 pAddend) {
        super.addDeltaMovement(Vec3.ZERO);
    }

    @Override
    public boolean isPushedByFluid(FluidType pFluidType) {
        return false;
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    public AnimationManager<CorruptedCauldron> getAnimationManager() {
        return this.animationManager;
    }

    @Override
    public List<ActionManager<CorruptedCauldron>> getActionManagers() {
        return List.of(this.actionManager);
    }

    @Override
    public boolean isAlliedTo(Entity pEntity) {
        return pEntity instanceof ConjuredSlime || super.isAlliedTo(pEntity);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource pSource) {
        if (super.isInvulnerableTo(pSource)) {
            return true;
        }

        if (pSource.getDirectEntity() instanceof Projectile projectile) {
            Entity shooter = projectile.getOwner();

            if (shooter == null) {
                shooter = pSource.getEntity();
            }

            if (shooter != null) {
                return this.distanceToSqr(shooter) > 25.0 * 25.0;
            }
        }

        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer pPlayer) {
        super.startSeenByPlayer(pPlayer);
        this.addBossBarPlayer(this.bossBar, pPlayer, 0);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer pPlayer) {
        super.stopSeenByPlayer(pPlayer);
        this.removeBossBarPlayer(this.bossBar, pPlayer);
    }

    @Override
    public void tick() {
        if (this.level().isClientSide() && this.tickCount % 5 == 0 && !DTConfigManager.CLIENT.reducedParticles.get()) {
            AAALevel.addParticle(this.level(), DTEffeks.CAULDRON_SMOKE.clone().bindOnEntity(this).scale(0.8F));
        }

        if (this.level().isClientSide()) {
            this.actionGlowOld = this.getEntityData().get(DATA_ACTION_GLOW);

            if (this.isDeadOrDying()) {
                if (this.clientDeathTick < 0) {
                    this.clientDeathTick = this.tickCount;
                    this.deathAnimation.forceStart();
                }
            } else {
                this.clientDeathTick = -1;

                if (this.getHealth() < this.getMaxHealth() * 0.5F) {
                    this.idleAnimation.stop();
                    this.intenseIdleAnimation.start();
                } else {
                    this.intenseIdleAnimation.stop();
                    this.idleAnimation.start();
                }
            }
        } else {
            if (!this.isDeadOrDying()) {
                this.actionManager.tick();

                this.syncAggroed(DATA_AGGROED);

                float glow = Mth.clamp(this.getEntityData().get(DATA_ACTION_GLOW) + (this.actionManager.isBusy() ? 0.1F : -0.1F), 0.0F, 1.0F);
                this.getEntityData().set(DATA_ACTION_GLOW, glow);
            }

            this.bossBar.setProgress(this.getHealth() / this.getMaxHealth());
        }

        super.tick();
    }

    @Override
    protected void tickDeath() {
        this.deathTime++;

        if (this.deathTime >= 100 && !this.level().isClientSide() && !this.isRemoved()) {
            this.level().broadcastEntityEvent(this, (byte) 60);
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    public void die(DamageSource pCause) {
        super.die(pCause);

        if (!this.isDeadOrDying() || this.level().isClientSide()) {
            return;
        }

        List<LivingEntity> allies = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(128.0));

        for (LivingEntity ally : allies) {
            if (this.isAlliedTo(ally)) {
                this.level().broadcastEntityEvent(ally, (byte) 60);
                ally.discard();
            }
        }
    }


    @Override
    protected float getSoundVolume() {
        return 3.0F;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return DTSoundEvents.CORRUPTED_CAULDRON_IDLE.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource pDamageSource) {
        return DTSoundEvents.CORRUPTED_CAULDRON_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return DTSoundEvents.CORRUPTED_CAULDRON_DEATH.get();
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }
}

package com.ratrod.dungeonstakeover.common.entities.projectile;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvents;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class ConjuredBall extends AbstractHurtingProjectile {
    private static final EntityDataAccessor<Boolean> MARKED_FOR_REMOVAL = SynchedEntityData.defineId(ConjuredBall.class, EntityDataSerializers.BOOLEAN);

    protected int deathTick;
    protected double knockback;
    protected boolean exploded;

    public ConjuredBall(EntityType<? extends ConjuredBall> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public ConjuredBall(EntityType<? extends ConjuredBall> pEntityType, double pX, double pY, double pZ, Level pLevel) {
        super(pEntityType, pX, pY, pZ, 0.0D, 0.0D, 0.0D, pLevel);
    }

    public ConjuredBall(EntityType<? extends ConjuredBall> pEntityType, LivingEntity pShooter, Level pLevel) {
        super(pEntityType, pLevel);

        this.setOwner(pShooter);
        this.moveTo(pShooter.getX(), pShooter.getEyeY(), pShooter.getZ(), pShooter.getYRot(), pShooter.getXRot());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();

        this.entityData.define(MARKED_FOR_REMOVAL, false);
    }

    public boolean isMarkedForRemoval() {
        return this.entityData.get(MARKED_FOR_REMOVAL);
    }

    public void setMarkedForRemoval(boolean pMarkedForRemoval) {
        this.entityData.set(MARKED_FOR_REMOVAL, pMarkedForRemoval);
    }

    public double getKnockback() {
        return this.knockback;
    }

    public void setKnockback(double pKnockback) {
        this.knockback = pKnockback;
    }

    public void handleInitialMovement(Entity pShooter, double pSpawnHeight, double pXOffset, double pYOffset, double pZOffset) {
        Vec3 direction = new Vec3(pXOffset, pYOffset, pZOffset);
        double length = direction.length();
        float yRot = pShooter.getYRot();
        float xRot = pShooter.getXRot();

        if (length > 0.0) {
            Vec3 normalized = direction.normalize();

            yRot = (float) (Mth.atan2(normalized.z, normalized.x) * (180.0 / Math.PI)) + 90.0F;
            xRot = (float) (Mth.atan2(normalized.horizontalDistance(), normalized.y) * (180.0 / Math.PI)) - 90.0F;

            double speed = DTConfigManager.COMMON.conjuredSlimeProjectileSpeed.get();

            this.xPower = normalized.x * speed;
            this.yPower = normalized.y * speed;
            this.zPower = normalized.z * speed;
        }

        this.setOwner(pShooter);
        this.moveTo(pShooter.getX(), pShooter.getY() + pSpawnHeight, pShooter.getZ(), yRot, xRot);

        this.hasImpulse = true;
    }

    @Override
    protected void onHitEntity(EntityHitResult pResult) {
        super.onHitEntity(pResult);

        if (this.deathTick > 0) {
            return;
        }

        Entity hitEntity = pResult.getEntity();
        Entity owner = this.getOwner();

        if (hitEntity == null || this.isAlliedTo(hitEntity) || (owner != null && (owner.isAlliedTo(hitEntity) || hitEntity.isAlliedTo(owner) || owner.getClass() == hitEntity.getClass()))) {
            return;
        }

        if (this.knockback > 0.0) {
            double knockbackResistance = hitEntity instanceof LivingEntity livingEntity ? Math.max(0.0, 1.0 - livingEntity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)) : 1.0;
            Vec3 knockbackFactor = this.getDeltaMovement().multiply(1.0, 0.0, 1.0).normalize().scale(this.knockback * 0.6 * knockbackResistance);

            if (knockbackFactor.length() > 0.0) {
                hitEntity.push(knockbackFactor.x, 0.1, knockbackFactor.z);
            }
        }

        if (!this.level().isClientSide() && owner instanceof LivingEntity livingOwner && hitEntity instanceof LivingEntity livingHit) {
            DamageSource damageSource = this.damageSources().mobProjectile(this, livingOwner);

            livingHit.invulnerableTime = 0;
            int damage = DTConfigManager.COMMON.conjuredSlimeProjectileDamage.get().intValue();

            if (livingHit.hurt(damageSource, damage) && this.level() instanceof ServerLevel serverLevel) {
                EnchantmentHelper.doPostDamageEffects(livingHit, livingOwner);
            }
        }

        this.explode(this.getImpactPoint(hitEntity));
        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult pResult) {
        super.onHitBlock(pResult);

        this.explode(pResult.getLocation());
        this.discard();
    }

    private Vec3 getImpactPoint(Entity pTarget) {
        AABB box = pTarget.getBoundingBox();
        Vec3 from = this.position();
        Vec3 contact = new Vec3(Mth.clamp(from.x, box.minX, box.maxX), Mth.clamp(from.y, box.minY, box.maxY), Mth.clamp(from.z, box.minZ, box.maxZ));

        return box.clip(from, from.add(this.getDeltaMovement())).orElse(contact);
    }

    private void explode(Vec3 pPos) {
        if (this.exploded) {
            return;
        }

        this.exploded = true;
        this.spawnExplosion(pPos);
    }

    private void spawnExplosion(Vec3 pPos) {
        if (!DTConfigManager.CLIENT.reducedParticles.get() && this.level().isClientSide()) {
            AAALevel.addParticle(this.level(), DTEffeks.CONJURED_BALL_EXPLOSION.position(pPos));
        }

        this.playSound(SoundEvents.SLIME_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    @Override
    protected @Nullable ParticleOptions getTrailParticle() {
        return null;
    }

    @Override
    public void tick() {
        if (this.level().isClientSide() && !DTConfigManager.CLIENT.reducedParticles.get() && !this.isMarkedForRemoval() && this.tickCount % 3 == 0) {
            AAALevel.addParticle(level(), DTEffeks.CONJURED_BALL_TRAIL.paced("conjured_ball_trail", this.getId(), this.tickCount, 3, 5).position(this.getX(), this.getY() + 0.175D, this.getZ()).scale(0.6F));
        }

        super.tick();

        if (this.isRemoved()) {
            this.explode(this.position());
            return;
        }

        if (this.tickCount >= 60 && !this.isMarkedForRemoval()) {
            this.setMarkedForRemoval(true);
            this.explode(this.position());
        }

        if (this.isMarkedForRemoval() && ++this.deathTick >= 5) {
            this.discard();
        }
    }

    @Override
    protected float getInertia() {
        return 0.9F;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount) {
        return false;
    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);

        pCompound.putInt("DeathTick", this.deathTick);
        pCompound.putDouble("Knockback", this.knockback);
        pCompound.putBoolean("Exploded", this.exploded);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);

        this.deathTick = pCompound.getInt("DeathTick");
        this.knockback = pCompound.getDouble("Knockback");
        this.exploded = pCompound.getBoolean("Exploded");
    }
}

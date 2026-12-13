package com.ratrod.dungeonstakeover.common.entities.projectile;

import com.ratrod.dungeonstakeover.common.entities.misc.ConjuredFire;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class AcidBomb extends Entity {

    private @Nullable EntityType<?> storedEntity;
    private @Nullable BlockPos spawnerPos;
    private @Nullable LivingEntity owner;

    public AcidBomb(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public void setStoredEntity(EntityType<?> pStoredEntity) {
        this.storedEntity = pStoredEntity;
    }

    public void setSpawnerPos(BlockPos pSpawnerPos) {
        this.spawnerPos = pSpawnerPos;
    }

    public void setOwner(@Nullable LivingEntity pOwner) {
        this.owner = pOwner;
    }

    @Override
    public void tick() {

        if (this.firstTick && this.level().isClientSide) {
            AAALevel.addParticle(level(), DTEffeks.ACID_BOMB_TRAIL.clone().bindOnEntity(this).scale(0.1F));
        }

        super.tick();

        double gravity = 0.04D;

        if (!this.isNoGravity()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0D, -gravity, 0.0D));
        }

        this.move(MoverType.SELF, this.getDeltaMovement());

        if (!this.level().isClientSide && this.onGround()) {
            AAALevel.addParticle(level(), DTEffeks.ACID_BOMB_LAND.clone().scale(0.3F).position(this.position().add(0, 0.75, 0)));
            this.explode();

            if (DTConfigManager.COMMON.corruptedCauldronAcidBombConjuredFire.get()) {
                this.spawnConjuredFires((ServerLevel) level());
            }

            this.spawnStoredEntity((ServerLevel) level());
            this.discard();
        }
    }

    private void spawnConjuredFires(ServerLevel pLevel) {
        double x = this.getX();
        double y = this.getY();
        double z = this.getZ();

        pLevel.addFreshEntity(new ConjuredFire(pLevel, x, y, z, this.owner));
        pLevel.addFreshEntity(new ConjuredFire(pLevel, x + 1.0D, y, z, this.owner));
        pLevel.addFreshEntity(new ConjuredFire(pLevel, x - 1.0D, y, z, this.owner));
        pLevel.addFreshEntity(new ConjuredFire(pLevel, x, y, z + 1.0D, this.owner));
        pLevel.addFreshEntity(new ConjuredFire(pLevel, x, y, z - 1.0D, this.owner));
    }

    private void explode() {
        double radius = DTConfigManager.COMMON.corruptedCauldronAcidBombRadius.get();
        double radiusSqr = radius * radius;

        for (LivingEntity livingEntity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(radius))) {
            if (livingEntity.distanceToSqr(this) > radiusSqr || !this.canDamageTo(livingEntity)) {
                continue;
            }

            livingEntity.invulnerableTime = 0;
                livingEntity.hurt(this.damageSources().explosion(this, null), DTConfigManager.COMMON.corruptedCauldronAcidBombDamage.get().floatValue());
        }

        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 4.0F, (1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F) * 0.7F);
    }

    private boolean canDamageTo(LivingEntity pTarget) {
        LivingEntity owner = this.owner;

        if (owner == null) {
            return true;
        }

        if (pTarget == owner || owner.isAlliedTo(pTarget)) {
            return false;
        }

        if (owner instanceof Mob mobOwner && mobOwner instanceof Enemy && pTarget instanceof Enemy && mobOwner.getTarget() != pTarget) {
            return false;
        }

        return true;
    }

    private void spawnStoredEntity(ServerLevel pLevel) {
        EntityType<?> type = this.storedEntity;

        if (type == null) {
            return;
        }

        Entity entity = type.create(pLevel);

        if (entity == null) {
            return;
        }

        entity.moveTo(this.getX(), this.getY(), this.getZ(), pLevel.getRandom().nextFloat() * 360.0F, 0.0F);

        if (entity instanceof Mob mob) {
            mob.finalizeSpawn(pLevel, pLevel.getCurrentDifficultyAt(this.blockPosition()), MobSpawnType.SPAWNER, null);
            mob.setPersistenceRequired();
        }

        pLevel.addFreshEntityWithPassengers(entity);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {

    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        String entity = pCompound.getString("StoredEntity");
        this.storedEntity = entity.isEmpty() ? null : EntityType.byString(entity).orElse(null);
        this.spawnerPos = pCompound.contains("SpawnerPos") ? BlockPos.of(pCompound.getLong("SpawnerPos")) : null;
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putString("StoredEntity", this.storedEntity == null ? "" : EntityType.getKey(this.storedEntity).toString());

        if (this.spawnerPos != null) {
            pCompound.putLong("SpawnerPos", this.spawnerPos.asLong());
        }
    }
}

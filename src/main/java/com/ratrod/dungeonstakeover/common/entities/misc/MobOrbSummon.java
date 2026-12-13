package com.ratrod.dungeonstakeover.common.entities.misc;

import com.ratrod.dungeonstakeover.client.particles.DTParticleEmitterInfo;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import com.ratrod.dungeonstakeover.util.MinionUtil;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;
import java.util.function.Consumer;

public class MobOrbSummon extends Entity {
    public static final int APPEAR_TICK = 18;

    private @Nullable LivingEntity owner;
    private @Nullable UUID ownerUUID;
    private @Nullable EntityType<?> mobType;
    private @Nullable BlockPos removeBlock;
    private boolean inheritsOwnerTarget = true;
    private boolean appeared;
    private boolean summoned;
    private ParticleEmitterInfo circleEffek = DTEffeks.ORB_SUMMON_CIRCLE;
    private ParticleEmitterInfo burstEffek = DTEffeks.ORB_SUMMON;
    private float effekScale = 1.0F;
    private @Nullable SoundEvent sound;
    private float soundVolume = 1.0F;
    private float soundPitch = 1.0F;
    private @Nullable Consumer<Mob> summonAction;
    private @Nullable CompoundTag entityNbt;

    public MobOrbSummon(EntityType<? extends MobOrbSummon> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);

        this.setNoGravity(true);
    }

    public MobOrbSummon setOwner(@Nullable LivingEntity pOwner) {
        this.owner = pOwner;
        this.ownerUUID = pOwner == null ? null : pOwner.getUUID();

        return this;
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

    public MobOrbSummon setMobType(EntityType<?> pMobType) {
        this.mobType = pMobType;

        return this;
    }

    public MobOrbSummon setRemoveBlock(@Nullable BlockPos pRemoveBlock) {
        this.removeBlock = pRemoveBlock == null ? null : pRemoveBlock.immutable();

        return this;
    }

    public MobOrbSummon setInheritsOwnerTarget(boolean pInheritsOwnerTarget) {
        this.inheritsOwnerTarget = pInheritsOwnerTarget;

        return this;
    }

    public MobOrbSummon setEffeks(ParticleEmitterInfo pCircleEffek, ParticleEmitterInfo pBurstEffek) {
        this.circleEffek = pCircleEffek;
        this.burstEffek = pBurstEffek;

        return this;
    }

    public MobOrbSummon setEffekScale(float pEffekScale) {
        this.effekScale = pEffekScale;

        return this;
    }

    public MobOrbSummon setSound(@Nullable SoundEvent pSound, float pVolume, float pPitch) {
        this.sound = pSound;
        this.soundVolume = pVolume;
        this.soundPitch = pPitch;

        return this;
    }

    public MobOrbSummon setSummonAction(@Nullable Consumer<Mob> pSummonAction) {
        this.summonAction = pSummonAction;

        return this;
    }

    public MobOrbSummon setEntityNbt(@Nullable CompoundTag pEntityNbt) {
        this.entityNbt = pEntityNbt == null || pEntityNbt.isEmpty() ? null : pEntityNbt.copy();

        return this;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            return;
        }

        if (this.summoned) {
            this.discard();

            return;
        }

        if (!this.appeared && this.tickCount >= APPEAR_TICK) {
            this.appeared = true;
            this.appear();
        }

        if (this.tickCount >= APPEAR_TICK + 18) {
            this.summon();
            this.discard();
        }
    }

    private void appear() {
        this.spawnEffek(this.circleEffek);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), DTSoundEvents.MOB_ORB_APPEAR.get(), SoundSource.HOSTILE, 3.0F, 1.0F);
    }

    private void summon() {
        if (this.summoned) {
            return;
        }

        this.summoned = true;

        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        if (this.removeBlock != null) {
            serverLevel.removeBlock(this.removeBlock, false);
        }

        this.spawnEffek(this.burstEffek);

        if (this.sound != null) {
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), this.sound, SoundSource.HOSTILE, this.soundVolume, this.soundPitch);
        }

        EntityType<?> type = this.mobType;

        if (type == null) {
            return;
        }

        Entity entity = type.create(serverLevel);

        if (!(entity instanceof Mob mob)) {
            return;
        }

        float yaw = this.getYRot();

        mob.moveTo(this.getX(), this.getY(), this.getZ(), yaw, 0.0F);
        mob.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(this.blockPosition()), MobSpawnType.MOB_SUMMONED, null);

        if (this.entityNbt != null) {
            applyEntityNbt(mob, this.entityNbt);
            mob.moveTo(this.getX(), this.getY(), this.getZ(), yaw, 0.0F);
        }

        mob.setYHeadRot(yaw);
        mob.setYBodyRot(yaw);
        mob.setPersistenceRequired();

        LivingEntity owner = this.getOwner();

        MinionUtil.setSunImmune(mob, true);

        if (owner != null) {
            MinionUtil.setMinionOwner(mob, owner);
        }

        if (this.inheritsOwnerTarget && owner instanceof Mob mobOwner && mobOwner.getTarget() != null) {
            mob.setTarget(mobOwner.getTarget());
        }

        if (this.summonAction != null) {
            this.summonAction.accept(mob);
        }

        serverLevel.addFreshEntityWithPassengers(mob);
    }

    private static void applyEntityNbt(Entity pEntity, CompoundTag pTag) {
        CompoundTag saved = pEntity.saveWithoutId(new CompoundTag());
        UUID uuid = pEntity.getUUID();
        saved.merge(pTag);
        pEntity.load(saved);
        pEntity.setUUID(uuid);
    }

    private void spawnEffek(ParticleEmitterInfo pEffek) {
        if (this.level().isClientSide() || pEffek == null) {
            return;
        }

        AAALevel.addParticle(this.level(), pEffek.clone().position(this.getX(), this.getY() + 0.1D, this.getZ()).scale(this.effekScale));
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        if (pCompound.hasUUID("Owner")) {
            this.ownerUUID = pCompound.getUUID("Owner");
        }

        this.mobType = EntityType.byString(pCompound.getString("MobType")).orElse(null);
        this.inheritsOwnerTarget = pCompound.getBoolean("InheritsOwnerTarget");
        this.appeared = pCompound.getBoolean("Appeared");
        this.summoned = pCompound.getBoolean("Summoned");
        this.effekScale = pCompound.getFloat("EffekScale");
        this.soundVolume = pCompound.getFloat("SoundVolume");
        this.soundPitch = pCompound.getFloat("SoundPitch");
        this.circleEffek = readEffek(pCompound, "CircleEffek", this.circleEffek);
        this.burstEffek = readEffek(pCompound, "BurstEffek", this.burstEffek);
        this.sound = readSound(pCompound);

        if (pCompound.contains("RemoveBlock")) {
            this.removeBlock = BlockPos.of(pCompound.getLong("RemoveBlock"));
        }

        if (pCompound.contains("EntityNbt", Tag.TAG_COMPOUND)) {
            this.entityNbt = pCompound.getCompound("EntityNbt");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        if (this.ownerUUID != null) {
            pCompound.putUUID("Owner", this.ownerUUID);
        }

        if (this.mobType != null) {
            pCompound.putString("MobType", EntityType.getKey(this.mobType).toString());
        }

        pCompound.putBoolean("InheritsOwnerTarget", this.inheritsOwnerTarget);
        pCompound.putBoolean("Appeared", this.appeared);
        pCompound.putBoolean("Summoned", this.summoned);
        pCompound.putFloat("EffekScale", this.effekScale);
        pCompound.putFloat("SoundVolume", this.soundVolume);
        pCompound.putFloat("SoundPitch", this.soundPitch);

        if (this.circleEffek != null) {
            pCompound.putString("CircleEffek", this.circleEffek.effek.toString());
        }

        if (this.burstEffek != null) {
            pCompound.putString("BurstEffek", this.burstEffek.effek.toString());
        }

        if (this.sound != null) {
            ResourceLocation soundId = BuiltInRegistries.SOUND_EVENT.getKey(this.sound);

            if (soundId != null) {
                pCompound.putString("Sound", soundId.toString());
            }
        }

        if (this.removeBlock != null) {
            pCompound.putLong("RemoveBlock", this.removeBlock.asLong());
        }

        if (this.entityNbt != null) {
            pCompound.put("EntityNbt", this.entityNbt.copy());
        }
    }

    private static ParticleEmitterInfo readEffek(CompoundTag pCompound, String pKey, ParticleEmitterInfo pFallback) {
        ResourceLocation id = ResourceLocation.tryParse(pCompound.getString(pKey));

        return id == null ? pFallback : new DTParticleEmitterInfo(id);
    }

    private static @Nullable SoundEvent readSound(CompoundTag pCompound) {
        ResourceLocation id = ResourceLocation.tryParse(pCompound.getString("Sound"));

        return id == null ? null : BuiltInRegistries.SOUND_EVENT.get(id);
    }
}

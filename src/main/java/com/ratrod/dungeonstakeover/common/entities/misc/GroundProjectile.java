package com.ratrod.dungeonstakeover.common.entities.misc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class GroundProjectile extends Entity {
    protected int warmupDelayTicks;
    protected boolean sentTrapEvent;
    protected boolean playSound;
    protected int lifeTicks = 200;
    protected int animationTicks = 22;
    protected LivingEntity owner;
    protected UUID ownerUUID;

    public GroundProjectile(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public void setOwner(@Nullable LivingEntity pOwner) {
        this.owner = pOwner;
        this.ownerUUID = pOwner == null ? null : pOwner.getUUID();
    }

    @Nullable
    public LivingEntity getOwner() {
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
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        if (pCompound.contains("LifeTicks")) {
            this.lifeTicks = pCompound.getInt("LifeTicks");
        }

        this.warmupDelayTicks = pCompound.getInt("Warmup");
        this.playSound = pCompound.getBoolean("PlaySound");

        if (pCompound.contains("sentEvent")) {
            this.sentTrapEvent = pCompound.getBoolean("sentEvent");
        }

        if (pCompound.hasUUID("Owner")) {
            this.ownerUUID = pCompound.getUUID("Owner");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putInt("LifeTicks", this.lifeTicks);
        pCompound.putInt("Warmup", this.warmupDelayTicks);
        pCompound.putBoolean("PlaySound", this.playSound);
        pCompound.putBoolean("sentEvent", this.sentTrapEvent);

        if (this.ownerUUID != null) {
            pCompound.putUUID("Owner", this.ownerUUID);
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide() && this.sentTrapEvent) {
            this.level().broadcastEntityEvent(this, (byte) 4);
        }
    }

    public float getAnimationProgress(float pPartialTick) {
        if (!this.sentTrapEvent) {
            return 0.0F;
        } else if (this.lifeTicks <= 12) {
            int i = this.lifeTicks - 2;

            return i <= 0 ? 1.0F : 1.0F - ((float) i - pPartialTick) / 20.0F;
        } else {
            return 1.0F - (float) this.animationTicks / 20.0F;
        }
    }

    @Override
    public void handleEntityEvent(byte pId) {
        super.handleEntityEvent(pId);

        if (pId == 4) {
            this.sentTrapEvent = true;
        }
    }
}

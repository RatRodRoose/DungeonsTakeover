package com.ratrod.dungeonstakeover.common.entities.misc;

import com.ratrod.dungeonstakeover.api.animation.entity.AnimationCall;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationManager;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimation;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimationHost;
import com.ratrod.dungeonstakeover.client.animations.misc.ArchIllagerAnimations;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.network.s2c.ManageAnimationStatePacket;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class ArchIllagerApparition extends Entity implements ManagedAnimationHost {

    private final AnimationManager<ArchIllagerApparition> animationManager = new AnimationManager<>(this);
    public final ManagedAnimation scaleAnimation = new ManagedAnimation(this, () -> () -> ArchIllagerAnimations.SCALE);
    public final ManagedAnimation bossSummonAnimation = new ManagedAnimation(this, () -> () -> ArchIllagerAnimations.BOSS_SUMMON);
    private String mobId = "";
    private @Nullable CompoundTag entityNbt;
    private @Nullable BlockPos origin;
    private boolean orbSpawned;
    private boolean finished;
    private int summonTicks;

    public ArchIllagerApparition(EntityType<? extends ArchIllagerApparition> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);

        this.setNoGravity(true);
        this.noPhysics = true;
    }

    public void setMobId(String mobId) {
        this.mobId = mobId;
    }

    public void setEntityNbt(@Nullable CompoundTag pEntityNbt) {
        this.entityNbt = pEntityNbt == null || pEntityNbt.isEmpty() ? null : pEntityNbt.copy();
    }

    public void setOrigin(BlockPos origin) {
        this.origin = origin.immutable();
    }

    @Override
    public void tick() {
        super.tick();

        if (this.firstTick && this.level().isClientSide) {
            AAALevel.addParticle(this.level(), DTEffeks.ORB_TRAIL.clone().bindOnBone(this, "orb").scale(1.5F));
        }


        if (this.level().isClientSide()) {
            if (this.tickCount == 1) {
                this.scaleAnimation.start();
                this.bossSummonAnimation.start();
            }

        if (this.tickCount == 52) {
                AAALevel.addParticle(this.level(), DTEffeks.ARCH_ILLAGER_SUMMON_ORB_CHARGE.clone().bindOnBone(this, "orb").scale(2.0F));
            }

        if (this.tickCount >= 52 && this.tickCount < 52 + 5 * 4 && (this.tickCount - 52) % 4 == 0) {
                this.spawnOrbRays();
            }

            return;
        }

        this.summonTicks++;
        this.playSummonSounds();

        if (!this.orbSpawned && this.summonTicks >= 83 - MobOrbSummon.APPEAR_TICK) {
            this.orbSpawned = true;

            if (this.level() instanceof ServerLevel serverLevel) {
                this.summonOrb(serverLevel);
            }
        }

        if (!this.finished && this.summonTicks >= 128) {
            this.finished = true;

            if (this.level() instanceof ServerLevel serverLevel) {
                this.removeOrigin(serverLevel);
            }

            this.discard();
        }
    }

    private void spawnOrbRays() {
        DTEffeks.ARCH_ILLAGER_SUMMON_ORB_CHARGE_RAYS.spawnOnceAtBone(this, "orb");
    }

    private void playSummonSounds() {
        SoundEvent sound = switch (this.summonTicks) {
            case 1 -> DTSoundEvents.ARCH_ILLAGER_MIRROR_IN.value();
            case 16 -> DTSoundEvents.ARCH_ILLAGER_APPEAR_LAUGH.value();
            case 56 -> DTSoundEvents.ARCH_ILLAGER_LOAD_SPELL.value();
            case 81 -> DTSoundEvents.ARCH_ILLAGER_SPELL_CAST.value();
            case 83 -> DTSoundEvents.ARCH_ILLAGER_TAUNT.value();
            case 119 -> DTSoundEvents.ARCH_ILLAGER_MIRROR_OUT.value();
            default -> null;
        };

        if (sound != null) {
            this.level().playSound(null, this.getX(), this.getY() + this.getBbHeight() * 0.5D, this.getZ(), sound, SoundSource.HOSTILE, 2.0F, 1.0F);
        }
    }

    private void summonOrb(ServerLevel level) {
        EntityType<?> mobType = EntityType.byString(this.mobId).orElse(null);

        if (mobType == null) {
            return;
        }

        MobOrbSummon orb = DTEntityTypes.MOB_SUMMON_ORB.value().create(level);

        if (orb == null) {
            return;
        }

        Vec3 summonPos = this.origin == null ? this.position() : Vec3.atBottomCenterOf(this.origin);

        orb.moveTo(summonPos.x, summonPos.y, summonPos.z, this.getYRot(), 0.0F);
        orb.setMobType(mobType)
                .setEffeks(DTEffeks.ORB_SUMMON_CHARGE, DTEffeks.ORB_SUMMON)
                .setEffekScale(3.0F)
                .setEntityNbt(this.entityNbt);

        level.addFreshEntity(orb);
    }

    private void removeOrigin(ServerLevel level) {
        if (this.origin == null) {
            return;
        }

        if (level.getBlockState(this.origin).is(DTBlocks.BOSS_SUMMONER.value())) {
            level.removeBlock(this.origin, false);
        }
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
    public int tickCount() {
        return this.tickCount;
    }

    @Override
    public Level getLevel() {
        return super.level();
    }

    @Override
    public AnimationManager<?> getAnimationManager() {
        return this.animationManager;
    }

    @Override
    public void broadcastAnimationState(int animationId, AnimationCall action) {
        DTNetwork.sendToAll(new ManageAnimationStatePacket(this.getId(), animationId, action));
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        this.mobId = pCompound.getString("MobId");
        this.orbSpawned = pCompound.getBoolean("OrbSpawned");
        this.finished = pCompound.getBoolean("Finished");
        this.summonTicks = pCompound.getInt("SummonTicks");

        if (pCompound.contains("Origin")) {
            this.origin = BlockPos.of(pCompound.getLong("Origin"));
        }

        if (pCompound.contains("EntityNbt", Tag.TAG_COMPOUND)) {
            this.entityNbt = pCompound.getCompound("EntityNbt");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putString("MobId", this.mobId);
        pCompound.putBoolean("OrbSpawned", this.orbSpawned);
        pCompound.putBoolean("Finished", this.finished);
        pCompound.putInt("SummonTicks", this.summonTicks);

        if (this.origin != null) {
            pCompound.putLong("Origin", this.origin.asLong());
        }

        if (this.entityNbt != null) {
            pCompound.put("EntityNbt", this.entityNbt.copy());
        }
    }
}

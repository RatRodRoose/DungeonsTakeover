package com.ratrod.dungeonstakeover.common.entities.misc;

import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class MobSummon {
    private final Level level;
    private @Nullable LivingEntity owner;
    private @Nullable Vec3 pos;
    private double radius;
    private int count = 1;
    private final List<Entry> entries = new ArrayList<>();
    private boolean inheritsOwnerTarget = true;
    private ParticleEmitterInfo circleEffek = DTEffeks.ORB_SUMMON_CIRCLE;
    private ParticleEmitterInfo burstEffek = DTEffeks.ORB_SUMMON;
    private float effekScale = 1.0F;
    private @Nullable SoundEvent sound;
    private float soundVolume = 1.0F;
    private float soundPitch = 1.0F;
    private @Nullable Consumer<Mob> onSummon;

    private MobSummon(Level pLevel, @Nullable LivingEntity pOwner) {
        this.level = pLevel;
        this.owner = pOwner;
    }

    public static MobSummon create(Level pLevel) {
        return new MobSummon(pLevel, null);
    }

    public static MobSummon create(Level pLevel, @Nullable LivingEntity pOwner) {
        return new MobSummon(pLevel, pOwner);
    }

    public MobSummon at(Vec3 pPos) {
        this.pos = pPos;

        return this;
    }

    public MobSummon at(Entity pEntity) {
        return this.at(pEntity.position());
    }

    public MobSummon at(BlockPos pPos) {
        return this.at(Vec3.atBottomCenterOf(pPos));
    }

    public MobSummon owner(@Nullable LivingEntity pOwner) {
        this.owner = pOwner;

        return this;
    }

    public MobSummon count(int pCount) {
        this.count = Math.max(1, pCount);

        return this;
    }

    public MobSummon radius(double pRadius) {
        this.radius = Math.max(0.0D, pRadius);

        return this;
    }

    public MobSummon mob(EntityType<? extends Mob> pMobType) {
        this.entries.clear();

        return this.entry(pMobType, 1);
    }

    @SafeVarargs
    public final MobSummon mobs(EntityType<? extends Mob>... pMobTypes) {
        this.entries.clear();

        for (EntityType<? extends Mob> mobType : pMobTypes) {
            this.entry(mobType, 1);
        }

        return this;
    }

    public MobSummon entry(EntityType<? extends Mob> pMobType, int pWeight) {
        return this.entry(pMobType, pWeight, null);
    }

    public MobSummon entry(EntityType<? extends Mob> pMobType, int pWeight, @Nullable Consumer<Mob> pSetup) {
        this.entries.add(new Entry(pMobType, Math.max(1, pWeight), pSetup));

        return this;
    }

    public MobSummon inheritsOwnerTarget(boolean pInheritsOwnerTarget) {
        this.inheritsOwnerTarget = pInheritsOwnerTarget;

        return this;
    }

    public MobSummon effeks(ParticleEmitterInfo pCircleEffek, ParticleEmitterInfo pBurstEffek) {
        this.circleEffek = pCircleEffek;
        this.burstEffek = pBurstEffek;

        return this;
    }

    public MobSummon circleEffek(ParticleEmitterInfo pCircleEffek) {
        this.circleEffek = pCircleEffek;

        return this;
    }

    public MobSummon burstEffek(ParticleEmitterInfo pBurstEffek) {
        this.burstEffek = pBurstEffek;

        return this;
    }

    public MobSummon effekScale(float pEffekScale) {
        this.effekScale = pEffekScale;

        return this;
    }

    public MobSummon sound(@Nullable SoundEvent pSound, float pVolume, float pPitch) {
        this.sound = pSound;
        this.soundVolume = pVolume;
        this.soundPitch = pPitch;

        return this;
    }

    public MobSummon onSummon(@Nullable Consumer<Mob> pOnSummon) {
        this.onSummon = pOnSummon;

        return this;
    }

    public List<MobOrbSummon> spawn() {
        Vec3 anchor = this.getAnchor();
        List<MobOrbSummon> orbs = new ArrayList<>(this.count);

        for (int i = 0; i < this.count; i++) {
            MobOrbSummon orb = this.spawnOrb(this.getScatteredPos(anchor));

            if (orb != null) {
                orbs.add(orb);
            }
        }

        return orbs;
    }

    public @Nullable MobOrbSummon spawnAt(Vec3 pPos) {
        return this.spawnOrb(pPos);
    }

    private @Nullable MobOrbSummon spawnOrb(Vec3 pPos) {
        if (this.level.isClientSide() || this.entries.isEmpty()) {
            return null;
        }

        MobOrbSummon orb = DTEntityTypes.MOB_SUMMON_ORB.value().create(this.level);

        if (orb == null) {
            return null;
        }

        Entry entry = this.getWeightedEntry();

        orb.moveTo(pPos.x, pPos.y, pPos.z, this.level.getRandom().nextFloat() * 360.0F, 0.0F);
        orb.setOwner(this.owner)
                .setMobType(entry.type())
                .setInheritsOwnerTarget(this.inheritsOwnerTarget)
                .setEffeks(this.circleEffek, this.burstEffek)
                .setEffekScale(this.effekScale)
                .setSound(this.sound, this.soundVolume, this.soundPitch)
                .setSummonAction(this.getSetup(entry));

        this.level.addFreshEntity(orb);

        return orb;
    }

    private Entry getWeightedEntry() {
        int totalWeight = 0;

        for (Entry entry : this.entries) {
            totalWeight += entry.weight();
        }

        int roll = this.level.getRandom().nextInt(totalWeight);

        for (Entry entry : this.entries) {
            roll -= entry.weight();

            if (roll < 0) {
                return entry;
            }
        }

        return this.entries.get(this.entries.size() - 1);
    }

    private @Nullable Consumer<Mob> getSetup(Entry pEntry) {
        Consumer<Mob> setup = pEntry.setup();

        if (this.onSummon == null) {
            return setup;
        }

        return setup == null ? this.onSummon : setup.andThen(this.onSummon);
    }

    private Vec3 getAnchor() {
        if (this.pos != null) {
            return this.pos;
        }

        return this.owner != null ? this.owner.position() : Vec3.ZERO;
    }

    private Vec3 getScatteredPos(Vec3 pAnchor) {
        if (this.radius <= 0.0D) {
            return pAnchor;
        }

        double angle = this.level.getRandom().nextDouble() * Math.PI * 2.0D;
        double distance = Math.sqrt(this.level.getRandom().nextDouble()) * this.radius;

        return pAnchor.add(Math.cos(angle) * distance, 0.0D, Math.sin(angle) * distance);
    }

    private record Entry(EntityType<? extends Mob> type, int weight, @Nullable Consumer<Mob> setup) {
    }
}

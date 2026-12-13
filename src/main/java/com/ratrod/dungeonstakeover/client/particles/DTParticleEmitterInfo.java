package com.ratrod.dungeonstakeover.client.particles;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.misc.IMixinParticleEmitterInfo;
import com.ratrod.dungeonstakeover.util.RenderUtil;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class DTParticleEmitterInfo extends ParticleEmitterInfo {

    public DTParticleEmitterInfo(ResourceLocation effek) {
        super(effek);
    }

    public ParticleEmitterInfo named(ResourceLocation emitterName) {
        return new ParticleEmitterInfo(this.effek, emitterName);
    }

    public ParticleEmitterInfo paced(String base, int ownerId, int tick, int interval, int slots) {
        return this.named(DungeonsTakeover.prefix(base + "/" + ownerId + "/" + ((tick / interval) % slots)));
    }

    public DTParticleEmitterInfo bindOnBone(Entity entity, String boneName) {
        this.bindOnEntity(entity);
        ((IMixinParticleEmitterInfo) this).dt$setBoundBone(boneName);
        return this;
    }

    public DTParticleEmitterInfo bindOnBone(Entity entity, String boneName, Vec3 boneOffset) {
        this.bindOnBone(entity, boneName);
        this.entitySpaceRelativePosition(boneOffset);
        return this;
    }

    public boolean spawnOnceAtBone(Entity entity, String boneName) {
        return this.spawnOnceAtBone(entity, boneName, Vec3.ZERO, 0.0F);
    }

    public boolean spawnOnceAtBone(Entity entity, String boneName, Vec3 boneOffset, float partialTick) {
        Vec3 bonePos = RenderUtil.getBoneWorldPosition(entity, boneName, boneOffset, partialTick);

        if (bonePos == null) {
            return false;
        }

        AAALevel.addParticle(entity.level(), this.clone().position(bonePos));

        return true;
    }

    @Override
    public DTParticleEmitterInfo clone() {
        return (DTParticleEmitterInfo) super.clone();
    }
}
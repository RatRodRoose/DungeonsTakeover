package com.ratrod.dungeonstakeover.misc;

import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

public interface IMixinParticleEmitterInfo {

    void dt$setBoundBone(@Nullable String boneName);

    @Nullable String dt$getBoundBone();

    default ParticleEmitterInfo bindOnBone(Entity entity, String boneName) {
        ParticleEmitterInfo self = (ParticleEmitterInfo) this;

        self.bindOnEntity(entity);
        this.dt$setBoundBone(boneName);

        return self;
    }
}

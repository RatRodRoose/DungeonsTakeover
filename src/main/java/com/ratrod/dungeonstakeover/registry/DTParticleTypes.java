package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTParticleTypes {
    public static final DeferredRegisterTyped<ParticleType<?>> PARTICLE_TYPE = DeferredRegisterTyped.create(Registries.PARTICLE_TYPE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> FIREFLY = PARTICLE_TYPE.register("firefly", () -> new SimpleParticleType(false));
}

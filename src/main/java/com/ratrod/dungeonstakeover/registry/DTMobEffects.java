package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.effect.MushroomizedEffect;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTMobEffects {
    public static final DeferredRegisterTyped<MobEffect> MOB_EFFECT = DeferredRegisterTyped.create(BuiltInRegistries.MOB_EFFECT, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<MobEffect, MushroomizedEffect> MUSHROOMIZED = MOB_EFFECT.register("mushroomized", MushroomizedEffect::new);
}

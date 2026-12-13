package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.effect.MushroomizedEffect;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECT = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<MobEffect, MushroomizedEffect> MUSHROOMIZED = MOB_EFFECT.register("mushroomized", MushroomizedEffect::new);
}

package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.DensityFunction;

public class DTDensityFunctions {
    public static final ResourceKey<DensityFunction> SOGGY_SWAMP_MASK = ResourceKey.create(Registries.DENSITY_FUNCTION, DungeonsTakeover.prefix("soggy_swamp_mask"));
}

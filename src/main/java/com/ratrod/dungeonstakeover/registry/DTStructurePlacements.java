package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.structure.MinimumSpawnSpreadPlacement;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTStructurePlacements {
    public static final DeferredRegister<StructurePlacementType<?>> STRUCTURE_PLACEMENT_TYPE =
            DeferredRegister.create(BuiltInRegistries.STRUCTURE_PLACEMENT, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<StructurePlacementType<?>, StructurePlacementType<MinimumSpawnSpreadPlacement>> MIN_DISTANCE_SPREAD = STRUCTURE_PLACEMENT_TYPE.register("min_distance_spread", () -> MinimumSpawnSpreadPlacement.TYPE);
}

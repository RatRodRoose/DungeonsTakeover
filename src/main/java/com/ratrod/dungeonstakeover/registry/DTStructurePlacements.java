package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.structure.MinimumSpawnSpreadPlacement;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTStructurePlacements {
    public static final DeferredRegisterTyped<StructurePlacementType<?>> STRUCTURE_PLACEMENT_TYPE =
            DeferredRegisterTyped.create(BuiltInRegistries.STRUCTURE_PLACEMENT, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<StructurePlacementType<?>, StructurePlacementType<MinimumSpawnSpreadPlacement>> MIN_DISTANCE_SPREAD = STRUCTURE_PLACEMENT_TYPE.register("min_distance_spread", () -> MinimumSpawnSpreadPlacement.TYPE);
}

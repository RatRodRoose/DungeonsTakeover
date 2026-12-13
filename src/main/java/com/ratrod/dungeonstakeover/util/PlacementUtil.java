package com.ratrod.dungeonstakeover.util;

import com.ratrod.dungeonstakeover.common.worldgen.feature.SimpleSupplierStateProvider;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.InSquareBBPlacement;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.LowestHeightPlacement;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.SurfaceAreaCheckPlacement;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.SurfaceWaterDepthFilter;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.List;

public class PlacementUtil {
    public static ObjectArrayList<PlacementModifier> soggySwamp(BoundingBox trunkBB, int x, int z) {
        return ObjectArrayList.of(
                new InSquareBBPlacement(x, z),
                SurfaceWaterDepthFilter.forMaxDepth(0),
                new SurfaceAreaCheckPlacement(new SimpleSupplierStateProvider(() -> List.of(DTBlocks.SOGGY_GRASS_BLOCK.value().defaultBlockState(), DTBlocks.SOGGY_DIRT_BLOCK.value().defaultBlockState())), trunkBB),
                new LowestHeightPlacement(trunkBB, 5)
        );
    }
}

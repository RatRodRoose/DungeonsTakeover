package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.util.PlacementUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.material.Fluids;

import java.util.List;

public class DTPlacedFeatures {
    public static final ResourceKey<PlacedFeature> REED_PLANES_PATCH = registerPlacedFeature("reed_planes_patch");
    public static final ResourceKey<PlacedFeature> SOGGY_SWAMP_TREES = registerPlacedFeature("soggy_swamp_trees");
    public static final ResourceKey<PlacedFeature> PATCH_MUSCARIA = registerPlacedFeature("patch_muscaria");
    public static final ResourceKey<PlacedFeature> PATCH_SOGGY_FIDDLEHEAD = registerPlacedFeature("patch_soggy_fiddlehead");
    public static final ResourceKey<PlacedFeature> PATCH_LILY_LITTER = registerPlacedFeature("patch_lily_litter");
    public static final ResourceKey<PlacedFeature> SWAMP_BOULDERS = registerPlacedFeature("swamp_boulders");
    public static final ResourceKey<PlacedFeature> SOGGY_CLAY_DISK = registerPlacedFeature("soggy_clay_disk");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_1 = registerPlacedFeature("swamp_ruins_1");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_2 = registerPlacedFeature("swamp_ruins_2");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_3 = registerPlacedFeature("swamp_ruins_3");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_4 = registerPlacedFeature("swamp_ruins_4");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_5 = registerPlacedFeature("swamp_ruins_5");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_6 = registerPlacedFeature("swamp_ruins_6");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_7 = registerPlacedFeature("swamp_ruins_7");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_8 = registerPlacedFeature("swamp_ruins_8");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_9 = registerPlacedFeature("swamp_ruins_9");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_10 = registerPlacedFeature("swamp_ruins_10");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_11 = registerPlacedFeature("swamp_ruins_11");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS_12 = registerPlacedFeature("swamp_ruins_12");
    public static final ResourceKey<PlacedFeature> SWAMP_RUINS = registerPlacedFeature("swamp_ruins");

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> ctx) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = ctx.lookup(Registries.CONFIGURED_FEATURE);

        Holder<ConfiguredFeature<?, ?>> patchReedPlanes = configuredFeatures.getOrThrow(DTConfiguredFeatures.PATCH_REED_PLANES);
        Holder<ConfiguredFeature<?, ?>> soggySwampTrees = configuredFeatures.getOrThrow(DTConfiguredFeatures.SOGGY_SWAMP_TREES);
        Holder<ConfiguredFeature<?, ?>> patchMuscaria = configuredFeatures.getOrThrow(DTConfiguredFeatures.PATCH_MUSCARIA);
        Holder<ConfiguredFeature<?, ?>> patchSoggyFiddlehead = configuredFeatures.getOrThrow(DTConfiguredFeatures.PATCH_SOGGY_FIDDLEHEAD);
        Holder<ConfiguredFeature<?, ?>> patchLilyLitter = configuredFeatures.getOrThrow(DTConfiguredFeatures.PATCH_LILY_LITTER);
        Holder<ConfiguredFeature<?, ?>> swampBoulder = configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_BOULDER);

        PlacementUtils.register(ctx, REED_PLANES_PATCH, patchReedPlanes, VegetationPlacements.worldSurfaceSquaredWithCount(5));
        PlacementUtils.register(ctx, SOGGY_SWAMP_TREES, soggySwampTrees, List.of(PlacementUtils.countExtra(2, 0.1F, 1), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(2), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BiomeFilter.biome(), BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(Blocks.OAK_SAPLING.defaultBlockState(), BlockPos.ZERO))));
        PlacementUtils.register(ctx, PATCH_MUSCARIA, patchMuscaria, List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
        PlacementUtils.register(ctx, PATCH_SOGGY_FIDDLEHEAD, patchSoggyFiddlehead, List.of(RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
        PlacementUtils.register(ctx, PATCH_LILY_LITTER, patchLilyLitter, VegetationPlacements.worldSurfaceSquaredWithCount(5));
        PlacementUtils.register(ctx, SWAMP_BOULDERS, swampBoulder, List.of(RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), SurfaceWaterDepthFilter.forMaxDepth(2), PlacementUtils.HEIGHTMAP_OCEAN_FLOOR, BiomeFilter.biome(), BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), DTBlocks.SOGGY_GRASS_BLOCK.get()))));
        PlacementUtils.register(ctx, SOGGY_CLAY_DISK, configuredFeatures.getOrThrow(DTConfiguredFeatures.SOGGY_CLAY_DISK), List.of(InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BlockPredicateFilter.forPredicate(BlockPredicate.matchesFluids(Fluids.WATER)), BiomeFilter.biome()));

        PlacementUtils.register(ctx, SWAMP_RUINS_1, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_1), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 5, 9, 5), 6, 6));
        PlacementUtils.register(ctx, SWAMP_RUINS_2, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_2), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 3, 12, 3), 4, 4));
        PlacementUtils.register(ctx, SWAMP_RUINS_3, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_3), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 3, 12, 3), 4, 4));
        PlacementUtils.register(ctx, SWAMP_RUINS_4, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_4), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 6, 12, 6), 7, 7));
        PlacementUtils.register(ctx, SWAMP_RUINS_5, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_5), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 6, 12, 6), 7, 7));
        PlacementUtils.register(ctx, SWAMP_RUINS_6, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_6), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 7, 12, 16), 8, 17));
        PlacementUtils.register(ctx, SWAMP_RUINS_7, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_7), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 5, 12, 5), 6, 6));
        PlacementUtils.register(ctx, SWAMP_RUINS_8, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_8), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 2, 5, 12, 4), 5, 5));
        PlacementUtils.register(ctx, SWAMP_RUINS_9, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_9), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 5, 12, 5), 6, 6));
        PlacementUtils.register(ctx, SWAMP_RUINS_10, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_10), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 5, 12, 5), 6, 6));
        PlacementUtils.register(ctx, SWAMP_RUINS_11, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_11), PlacementUtil.soggySwamp(new BoundingBox(0, 0, 0, 3, 5, 16), 3, 16));
        PlacementUtils.register(ctx, SWAMP_RUINS_12, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS_12), PlacementUtil.soggySwamp(new BoundingBox(1, 0, 1, 8, 10, 8), 9, 9));
        PlacementUtils.register(ctx, SWAMP_RUINS, configuredFeatures.getOrThrow(DTConfiguredFeatures.SWAMP_RUINS), RarityFilter.onAverageOnceEvery(3));
    }

    private static ResourceKey<PlacedFeature> registerPlacedFeature(String placedFeatureName) {
        return registerPlacedFeature(DungeonsTakeover.prefix(placedFeatureName));
    }

    private static ResourceKey<PlacedFeature> registerPlacedFeature(ResourceLocation placedFeatureRL) {
        return ResourceKey.create(Registries.PLACED_FEATURE, placedFeatureRL);
    }
    public static void bootstrap() {

    }
}

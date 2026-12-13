package com.ratrod.dungeonstakeover.registry;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Either;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.LilyLitterBlock;
import com.ratrod.dungeonstakeover.common.block.ReedPlanesBlock;
import com.ratrod.dungeonstakeover.common.worldgen.feature.WeightedPlacedFeatureKey;
import com.ratrod.dungeonstakeover.common.worldgen.feature.configuration.NBTFeatureConfiguration;
import com.ratrod.dungeonstakeover.common.worldgen.feature.configuration.RandomKeySelectorFeatureConfiguration;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.DiskConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedBlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.material.Fluids;

import java.util.List;
import java.util.Optional;

public class DTConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_REED_PLANES = registerConfiguredFeature("patch_reed_planes");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SOGGY_SWAMP_TREES = registerConfiguredFeature("soggy_swamp_trees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_MUSCARIA = registerConfiguredFeature("patch_muscaria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_SOGGY_FIDDLEHEAD = registerConfiguredFeature("patch_soggy_fiddlehead");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_LILY_LITTER = registerConfiguredFeature("patch_lily_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_BOULDER = registerConfiguredFeature("swamp_boulder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SOGGY_CLAY_DISK = registerConfiguredFeature("soggy_clay_disk");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_1 = registerConfiguredFeature("swamp_ruins_1");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_2 = registerConfiguredFeature("swamp_ruins_2");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_3 = registerConfiguredFeature("swamp_ruins_3");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_4 = registerConfiguredFeature("swamp_ruins_4");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_5 = registerConfiguredFeature("swamp_ruins_5");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_6 = registerConfiguredFeature("swamp_ruins_6");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_7 = registerConfiguredFeature("swamp_ruins_7");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_8 = registerConfiguredFeature("swamp_ruins_8");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_9 = registerConfiguredFeature("swamp_ruins_9");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_10 = registerConfiguredFeature("swamp_ruins_10");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_11 = registerConfiguredFeature("swamp_ruins_11");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS_12 = registerConfiguredFeature("swamp_ruins_12");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_RUINS = registerConfiguredFeature("swamp_ruins");

    public static void bootstrap() {

    }

    public static void bootstrapConfiguredFeatures(BootstapContext<ConfiguredFeature<?, ?>> ctx) {
        FeatureUtils.register(ctx, PATCH_REED_PLANES, Feature.RANDOM_PATCH, new RandomPatchConfiguration(128, 3, 1, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(DTBlocks.REED_PLANES.value().defaultBlockState().setValue(ReedPlanesBlock.HALF, DoubleBlockHalf.LOWER).setValue(ReedPlanesBlock.WATERLOGGED, true))), BlockPredicate.allOf(BlockPredicate.matchesFluids(Vec3i.ZERO, Fluids.WATER), BlockPredicate.matchesBlocks(Direction.UP.getNormal(), Blocks.AIR)))));
        FeatureUtils.register(ctx, SOGGY_SWAMP_TREES, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG), new StraightTrunkPlacer(5, 3, 0), BlockStateProvider.simple(Blocks.OAK_LEAVES), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 3), new TwoLayersFeatureSize(1, 0, 1)).decorators(ImmutableList.of(new LeaveVineDecorator(0.25F))).build());
        FeatureUtils.register(ctx, PATCH_MUSCARIA, Feature.RANDOM_PATCH, new RandomPatchConfiguration(24, 2, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(DTBlocks.MUSCARIA.value().defaultBlockState(), 4).add(DTBlocks.LARGE_MUSCARIA.value().defaultBlockState(), 1))), BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), DTBlocks.SOGGY_GRASS_BLOCK.value(), DTBlocks.SOGGY_DIRT_BLOCK.value())))));
        FeatureUtils.register(ctx, PATCH_SOGGY_FIDDLEHEAD, Feature.RANDOM_PATCH, new RandomPatchConfiguration(24, 2, 3, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(DTBlocks.SOGGY_FIDDLEHEAD.value().defaultBlockState())), BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), DTBlocks.SOGGY_GRASS_BLOCK.value(), DTBlocks.SOGGY_DIRT_BLOCK.value())))));
        FeatureUtils.register(ctx, PATCH_LILY_LITTER, Feature.RANDOM_PATCH, new RandomPatchConfiguration(128, 3, 1, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(DTBlocks.LILY_LITTER.value().defaultBlockState().setValue(LilyLitterBlock.HALF, DoubleBlockHalf.LOWER).setValue(LilyLitterBlock.WATERLOGGED, true))), BlockPredicate.allOf(BlockPredicate.matchesFluids(Vec3i.ZERO, Fluids.WATER), BlockPredicate.matchesBlocks(Direction.UP.getNormal(), Blocks.AIR)))));
        FeatureUtils.register(ctx, SWAMP_BOULDER, DTFeatures.SWAMP_BOULDER.value(), NoneFeatureConfiguration.INSTANCE);
        FeatureUtils.register(ctx, SOGGY_CLAY_DISK, Feature.DISK, new DiskConfiguration(RuleBasedBlockStateProvider.simple(Blocks.CLAY), BlockPredicate.matchesBlocks(List.of(DTBlocks.SOGGY_DIRT_BLOCK.value(), Blocks.CLAY)), UniformInt.of(2, 3), 1));

        FeatureUtils.register(ctx, SWAMP_RUINS_1, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_1")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_2, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_2")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_3, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_3")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_4, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_4")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_5, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_5")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_6, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_6")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_7, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_7")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_8, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_8")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_9, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_9")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_10, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_10")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_11, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_11")), 0, Optional.empty()));
        FeatureUtils.register(ctx, SWAMP_RUINS_12, DTFeatures.NBT_FEATURE.value(), new NBTFeatureConfiguration(Either.left(DungeonsTakeover.prefix("nbt_features/swamp_ruins/swamp_ruins_12")), 0, Optional.empty()));

        FeatureUtils.register(ctx, SWAMP_RUINS, DTFeatures.RANDOM_KEY_SELECTOR.value(), new RandomKeySelectorFeatureConfiguration(List.of(
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_1, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_2, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_3, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_4, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_5, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_6, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_7, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_8, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_9, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_10, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_11, 0.083F),
                new WeightedPlacedFeatureKey(() -> DTPlacedFeatures.SWAMP_RUINS_12, 0.083F)
        ), () -> DTPlacedFeatures.SWAMP_RUINS_1));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> registerConfiguredFeature(String configFeatureName) {
        return registerConfiguredFeature(DungeonsTakeover.prefix(configFeatureName));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> registerConfiguredFeature(ResourceLocation configFeatureRL) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, configFeatureRL);
    }
}

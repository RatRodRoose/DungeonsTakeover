package com.ratrod.dungeonstakeover.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.ratrod.dungeonstakeover.common.worldgen.feature.configuration.RandomKeySelectorFeatureConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class RandomKeySelectorFeature extends Feature<RandomKeySelectorFeatureConfiguration> {

    public RandomKeySelectorFeature(Codec<RandomKeySelectorFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<RandomKeySelectorFeatureConfiguration> context) {
        RandomKeySelectorFeatureConfiguration config = context.config();
        RandomSource random = context.random();
        WorldGenLevel level = context.level();
        ChunkGenerator gen = context.chunkGenerator();
        BlockPos pos = context.origin();

        for (WeightedPlacedFeatureKey key : config.features) {
            if (random.nextFloat() < key.chance) {
                return key.place(level, gen, random, pos);
            }
        }

        return level.registryAccess().registryOrThrow(Registries.PLACED_FEATURE).getHolderOrThrow(config.defaultFeature.get()).value().place(level, gen, random, pos);
    }
}
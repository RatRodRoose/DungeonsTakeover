package com.ratrod.dungeonstakeover.common.worldgen.biome;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.DensityFunction;

public sealed interface BiomeCondition {
    static BiomeCondition climate(ClimateParameter pAxis, float pMin, float pMax) {
        return new ClimateCondition(pAxis, pMin, pMax);
    }

    static BiomeCondition climateAtLeast(ClimateParameter pAxis, float pMin) {
        return new ClimateCondition(pAxis, pMin, Float.MAX_VALUE);
    }

    static BiomeCondition climateAtMost(ClimateParameter pAxis, float pMax) {
        return new ClimateCondition(pAxis, -Float.MAX_VALUE, pMax);
    }

    static BiomeCondition noise(ResourceKey<DensityFunction> pFunction, float pMin, float pMax) {
        return new NoiseCondition(pFunction, pMin, pMax);
    }

    static BiomeCondition noiseAtLeast(ResourceKey<DensityFunction> pFunction, float pMin) {
        return new NoiseCondition(pFunction, pMin, Float.MAX_VALUE);
    }

    static BiomeCondition noiseAtMost(ResourceKey<DensityFunction> pFunction, float pMax) {
        return new NoiseCondition(pFunction, -Float.MAX_VALUE, pMax);
    }

    static boolean within(float pMin, float pMax, double pValue) {
        return pValue >= pMin && pValue <= pMax;
    }

    record ClimateCondition(ClimateParameter axis, float min, float max) implements BiomeCondition {
    }

    record NoiseCondition(ResourceKey<DensityFunction> function, float min, float max) implements BiomeCondition {
    }
}

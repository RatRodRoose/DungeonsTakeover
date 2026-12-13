package com.ratrod.dungeonstakeover.common.worldgen.biome;

import net.minecraft.world.level.biome.Climate;

public enum ClimateParameter {
    TEMPERATURE,
    HUMIDITY,
    CONTINENTALNESS,
    EROSION,
    DEPTH,
    WEIRDNESS;

    public double sample(Climate.TargetPoint pPoint) {
        return switch (this) {
            case TEMPERATURE -> pPoint.temperature() / 10000.0;
            case HUMIDITY -> pPoint.humidity() / 10000.0;
            case CONTINENTALNESS -> pPoint.continentalness() / 10000.0;
            case EROSION -> pPoint.erosion() / 10000.0;
            case DEPTH -> pPoint.depth() / 10000.0;
            case WEIRDNESS -> pPoint.weirdness() / 10000.0;
        };
    }
}

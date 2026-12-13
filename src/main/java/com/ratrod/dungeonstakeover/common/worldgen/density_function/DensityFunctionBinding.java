package com.ratrod.dungeonstakeover.common.worldgen.density_function;

import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.RandomState;

public final class DensityFunctionBinding {
    private DensityFunctionBinding() {
    }

    public static DensityFunction bind(DensityFunction pFunction, RandomState pState) {
        return pFunction.mapAll(new DensityFunction.Visitor() {
            @Override
            public DensityFunction apply(DensityFunction pVisited) {
                return pVisited;
            }

            @Override
            public DensityFunction.NoiseHolder visitNoise(DensityFunction.NoiseHolder pHolder) {
                if (pHolder.noise() != null) {
                    return pHolder;
                }
                return pHolder.noiseData().unwrapKey().map(pKey -> new DensityFunction.NoiseHolder(pHolder.noiseData(), pState.getOrCreateNoise(pKey))).orElse(pHolder);
            }
        });
    }
}

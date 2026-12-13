package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.common.worldgen.biome.definition.BiomeDefinition;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.common.worldgen.biome.BiomeCondition;
import com.ratrod.dungeonstakeover.common.worldgen.biome.ClimateParameter;
import com.ratrod.dungeonstakeover.common.worldgen.surface_rule.SurfaceRuleBuilder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Noises;

import java.util.List;

public final class DTBiomeDefinitions {
    public static final List<BiomeDefinition> ALL = List.of(soggySwamp());

    private DTBiomeDefinitions() {
    }

    private static BiomeDefinition soggySwamp() {
        return BiomeDefinition.of(
                        DTBiomes.SOGGY_SWAMP,
                        Level.OVERWORLD,
                        List.of(
                                BiomeCondition.noiseAtLeast(DTDensityFunctions.SOGGY_SWAMP_MASK, 0.25F),
                                BiomeCondition.climate(ClimateParameter.TEMPERATURE, -0.45F, 0.55F),
                                BiomeCondition.climateAtLeast(ClimateParameter.CONTINENTALNESS, -0.11F),
                                BiomeCondition.climateAtLeast(ClimateParameter.EROSION, 0.0F),
                                BiomeCondition.climateAtMost(ClimateParameter.DEPTH, 0.2F)
                        ))
                .withSurface(SurfaceRuleBuilder.create(DTBiomes.SOGGY_SWAMP)
                        .floodAt(62, Noises.SWAMP, -0.2D)
                        .surface(DTBlocks.SOGGY_GRASS_BLOCK.value().defaultBlockState(), DTBlocks.SOGGY_DIRT_BLOCK.value().defaultBlockState())
                        .underFloor(DTBlocks.SOGGY_DIRT_BLOCK.value().defaultBlockState())
                        .soilDepth(2, DTBlocks.SOGGY_DIRT_BLOCK.value().defaultBlockState())
                        .build())
                .whenEnabled(() -> DTConfigManager.COMMON.soggySwampEnabled.get());
    }
}

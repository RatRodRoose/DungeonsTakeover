package com.ratrod.dungeonstakeover.common.worldgen.biome.definition;

import com.ratrod.dungeonstakeover.common.worldgen.biome.BiomeCondition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.SurfaceRules;

import java.util.List;
import java.util.Optional;
import java.util.function.BooleanSupplier;

public record BiomeDefinition(ResourceKey<Biome> biome, ResourceKey<Level> dimension, List<BiomeCondition> conditions, Optional<SurfaceRules.RuleSource> surface, BooleanSupplier enabled) {
    public BiomeDefinition(ResourceKey<Biome> pBiome, ResourceKey<Level> pDimension, List<BiomeCondition> pConditions, Optional<SurfaceRules.RuleSource> pSurface) {
        this(pBiome, pDimension, pConditions, pSurface, () -> true);
    }

    public static BiomeDefinition of(ResourceKey<Biome> pBiome, ResourceKey<Level> pDimension, List<BiomeCondition> pConditions) {
        return new BiomeDefinition(pBiome, pDimension, List.copyOf(pConditions), Optional.empty());
    }

    public BiomeDefinition withSurface(SurfaceRules.RuleSource pSurface) {
        return new BiomeDefinition(this.biome, this.dimension, this.conditions, Optional.of(pSurface), this.enabled);
    }

    public BiomeDefinition whenEnabled(BooleanSupplier pEnabled) {
        return new BiomeDefinition(this.biome, this.dimension, this.conditions, this.surface, pEnabled);
    }

    public boolean isEnabled() {
        return this.enabled.getAsBoolean();
    }
}

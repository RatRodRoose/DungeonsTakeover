package com.ratrod.dungeonstakeover.common.worldgen.biome.data;

import com.ratrod.dungeonstakeover.registry.DTPlacedFeatures;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.placement.AquaticPlacements;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.sounds.Musics;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class MainlandBiomeData {
    public static Biome buildSoggySwamp(BootstrapContext<Biome> ctx) {
        HolderGetter<PlacedFeature> placedFeatureGetter = ctx.lookup(Registries.PLACED_FEATURE);
        HolderGetter<ConfiguredWorldCarver<?>> configuredCarverGetter = ctx.lookup(Registries.CONFIGURED_CARVER);

        Biome.BiomeBuilder baseSoggySwampBuilder = new Biome.BiomeBuilder();

        BiomeGenerationSettings.Builder generationSettingsBuilder = new BiomeGenerationSettings.Builder(placedFeatureGetter, configuredCarverGetter);
        MobSpawnSettings.Builder mobSpawnSettingsBuilder = new MobSpawnSettings.Builder();
        BiomeSpecialEffects.Builder specialEffectsBuilder = new BiomeSpecialEffects.Builder();

        // Generation Settings
        generationSettingsBuilder.addCarver(GenerationStep.Carving.AIR, Carvers.CAVE);
        generationSettingsBuilder.addCarver(GenerationStep.Carving.AIR, Carvers.CAVE_EXTRA_UNDERGROUND);
        generationSettingsBuilder.addCarver(GenerationStep.Carving.AIR, Carvers.CANYON);

        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, DTPlacedFeatures.SWAMP_RUINS);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.RAW_GENERATION, DTPlacedFeatures.SWAMP_BOULDERS);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, DTPlacedFeatures.SOGGY_CLAY_DISK);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, DTPlacedFeatures.REED_PLANES_PATCH);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, DTPlacedFeatures.SOGGY_SWAMP_TREES);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, DTPlacedFeatures.PATCH_SOGGY_FIDDLEHEAD);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_GRASS_NORMAL);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_WATERLILY);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_TALL_GRASS);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, DTPlacedFeatures.PATCH_MUSCARIA);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, DTPlacedFeatures.PATCH_LILY_LITTER);
        generationSettingsBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, AquaticPlacements.SEAGRASS_SWAMP);

        // Mob Spawns
        BiomeDefaultFeatures.farmAnimals(mobSpawnSettingsBuilder);
        BiomeDefaultFeatures.commonSpawns(mobSpawnSettingsBuilder, 70);
        mobSpawnSettingsBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SLIME, 1, 1, 1));
        mobSpawnSettingsBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.BOGGED, 30, 4, 4));
        mobSpawnSettingsBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(EntityType.FROG, 10, 2, 5));

        // Special Effects
        specialEffectsBuilder.backgroundMusic(Musics.createGameMusic(DTSoundEvents.SOGGY_SWAMP_MUSIC));
        specialEffectsBuilder.ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS);

        specialEffectsBuilder.fogColor(12638463).waterColor(6388580).waterFogColor(2302743).skyColor(7907327);
        specialEffectsBuilder.foliageColorOverride(6975545).grassColorOverride(6975545);

        // Base Biome
        baseSoggySwampBuilder.hasPrecipitation(true);

        baseSoggySwampBuilder.downfall(0.9F);
        baseSoggySwampBuilder.temperature(0.8F);

        baseSoggySwampBuilder.generationSettings(generationSettingsBuilder.build());
        baseSoggySwampBuilder.mobSpawnSettings(mobSpawnSettingsBuilder.build());
        baseSoggySwampBuilder.specialEffects(specialEffectsBuilder.build());

        return baseSoggySwampBuilder.build();
    }
}

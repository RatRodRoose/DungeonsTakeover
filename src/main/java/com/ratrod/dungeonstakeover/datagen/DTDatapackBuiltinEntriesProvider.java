package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTBiomes;
import com.ratrod.dungeonstakeover.registry.DTConfiguredFeatures;
import com.ratrod.dungeonstakeover.registry.DTPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class DTDatapackBuiltinEntriesProvider extends DatapackBuiltinEntriesProvider {
    public DTDatapackBuiltinEntriesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, REGISTRY_SET_BUILDER, Set.of(DungeonsTakeover.MOD_ID));

    }

    public static final RegistrySetBuilder REGISTRY_SET_BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, DTConfiguredFeatures::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, DTPlacedFeatures::bootstrapPlacedFeatures)
            .add(Registries.BIOME, DTBiomes::bootstrapBiomeData);
}
package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.datagen.loot.DTBlockLootTables;
import com.ratrod.dungeonstakeover.datagen.loot.DTChestLootTables;
import com.ratrod.dungeonstakeover.datagen.loot.DTEntityLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class DTLootTableProvider extends LootTableProvider {
    public DTLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Set.of(), List.of(
                new SubProviderEntry(DTBlockLootTables::new, LootContextParamSets.BLOCK),
                new SubProviderEntry(DTEntityLootTables::new, LootContextParamSets.ENTITY),
                new SubProviderEntry(DTChestLootTables::new, LootContextParamSets.CHEST)
        ), registries);
    }

    public static <T> Set<T> knownSet(final Registry<T> registry) {
        return StreamSupport
                .stream(registry.spliterator(), false)
                .filter(entry -> Optional.ofNullable(registry.getKey(entry))
                        .filter(key -> key.getNamespace().equals(DungeonsTakeover.MOD_ID))
                        .isPresent()).collect(Collectors.toSet());
    }
}
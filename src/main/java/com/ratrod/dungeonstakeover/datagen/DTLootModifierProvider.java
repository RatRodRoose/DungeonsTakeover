package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.loot.AddLootTableModifier;
import com.ratrod.dungeonstakeover.datagen.loot.DTLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class DTLootModifierProvider extends GlobalLootModifierProvider {
    public DTLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, DungeonsTakeover.MOD_ID);
    }

    @Override
    protected void start() {
        this.add("soul_harvester_in_ancient_city",
                new AddLootTableModifier(
                        new LootItemCondition[]{
                                AllOfCondition.allOf(
                                        AnyOfCondition.anyOf(
                                                LootTableIdCondition.builder(ResourceLocation.withDefaultNamespace("chests/ancient_city")),
                                                LootTableIdCondition.builder(ResourceLocation.withDefaultNamespace("chests/ancient_city_ice_box"))
                                        ),
                                        LootItemRandomChanceCondition.randomChance(0.1F)
                                ).build()
                        },
                        DTLootTables.SOUL_HARVESTER_ANCIENT_CITY
                )
        );
    }
}

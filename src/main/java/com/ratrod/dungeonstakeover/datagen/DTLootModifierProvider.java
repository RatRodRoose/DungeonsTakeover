package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.loot.AddLootTableModifier;
import com.ratrod.dungeonstakeover.datagen.loot.DTLootTables;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

public class DTLootModifierProvider extends GlobalLootModifierProvider {
    public DTLootModifierProvider(PackOutput output) {
        super(output, DungeonsTakeover.MOD_ID);
    }

    @Override
    protected void start() {
        this.add("soul_harvester_in_ancient_city",
                new AddLootTableModifier(
                        new LootItemCondition[]{
                                AllOfCondition.allOf(
                                        AnyOfCondition.anyOf(
                                                LootTableIdCondition.builder(new ResourceLocation("chests/ancient_city")),
                                                LootTableIdCondition.builder(new ResourceLocation("chests/ancient_city_ice_box"))
                                        ),
                                        LootItemRandomChanceCondition.randomChance(0.1F)
                                ).build()
                        },
                        DTLootTables.SOUL_HARVESTER_ANCIENT_CITY
                )
        );
    }
}

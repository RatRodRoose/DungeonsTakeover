package com.ratrod.dungeonstakeover.datagen.loot;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public class DTChestLootTables implements LootTableSubProvider {
    public static final ResourceKey<LootTable> SOGGY_SWAMP = ResourceKey.create(Registries.LOOT_TABLE, DungeonsTakeover.prefix("chests/soggy_swamp"));

    private final HolderLookup.Provider registries;

    public DTChestLootTables(HolderLookup.Provider registries) {
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        builder.accept(SOGGY_SWAMP, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(UniformGenerator.between(9, 13))
                        .add(LootItem.lootTableItem(Items.ROTTEN_FLESH)
                                .setWeight(20)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(Items.EMERALD)
                                .setWeight(20)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 5))))
                        .add(LootItem.lootTableItem(Items.SPIDER_EYE)
                                .setWeight(15)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.GUNPOWDER)
                                .setWeight(10)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.BONE)
                                .setWeight(15)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.POTION)
                                .setWeight(3)
                                .apply(SetPotionFunction.setPotion(Potions.HEALING)))
                        .add(LootItem.lootTableItem(Items.POTION)
                                .setWeight(3)
                                .apply(SetPotionFunction.setPotion(Potions.REGENERATION)))
                        .add(LootItem.lootTableItem(Items.POTION)
                                .setWeight(3)
                                .apply(SetPotionFunction.setPotion(Potions.SWIFTNESS)))
                        .add(LootItem.lootTableItem(DTItems.DEATHCAP_MUSHROOM.get())
                                .setWeight(2))
                        .add(LootItem.lootTableItem(DTItems.SOUL_HEALER.get())
                                .setWeight(2))
                        .add(LootItem.lootTableItem(DTItems.SOUL_KNIFE.get())
                                .setWeight(2))
                        .add(LootItem.lootTableItem(DTItems.SCATTER_CROSSBOW.get())
                                .setWeight(1))
                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE)
                                .setWeight(4))
                )
        );

        builder.accept(DTLootTables.SOUL_HARVESTER_ANCIENT_CITY, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(DTItems.SOUL_HARVESTER.get()))
                )
        );
    }
}

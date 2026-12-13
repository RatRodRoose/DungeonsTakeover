package com.ratrod.dungeonstakeover.datagen.loot;

import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.stream.Stream;

public class DTEntityLootTables extends EntityLootSubProvider {
    public DTEntityLootTables(HolderLookup.Provider registries) {
        super(FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    public void generate() {
        this.add(DTEntityTypes.CORRUPTED_CAULDRON.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(DTItems.CAULDRON_HELMET)
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                        )
                )
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(DTItems.DEATHCAP_MUSHROOM))
                        .add(LootItem.lootTableItem(DTItems.SCATTER_CROSSBOW))
                        .add(LootItem.lootTableItem(DTItems.SOUL_HARVESTER))
                        .add(LootItem.lootTableItem(DTItems.SOUL_HEALER))
                )
        );
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return Stream.of(
                DTEntityTypes.CORRUPTED_CAULDRON.get()
        );
    }
}
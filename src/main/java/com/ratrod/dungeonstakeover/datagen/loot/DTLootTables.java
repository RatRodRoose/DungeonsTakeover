package com.ratrod.dungeonstakeover.datagen.loot;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class DTLootTables {
    public static final ResourceKey<LootTable> SOUL_HARVESTER_ANCIENT_CITY = ResourceKey.create(Registries.LOOT_TABLE, DungeonsTakeover.prefix("chests/soul_harvester_ancient_city"));
}

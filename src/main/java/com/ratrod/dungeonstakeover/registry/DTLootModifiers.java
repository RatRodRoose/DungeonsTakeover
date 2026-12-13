package com.ratrod.dungeonstakeover.registry;

import com.mojang.serialization.Codec;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.loot.AddLootTableModifier;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.ForgeRegistries;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTLootModifiers {
    public static final DeferredRegisterTyped<Codec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIER_SERIALIZERS = DeferredRegisterTyped.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<Codec<? extends IGlobalLootModifier>, Codec<AddLootTableModifier>> ADD_LOOT_TABLE = GLOBAL_LOOT_MODIFIER_SERIALIZERS.register("add_loot_table", () -> AddLootTableModifier.CODEC);
}

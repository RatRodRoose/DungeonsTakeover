package com.ratrod.dungeonstakeover.registry;

import com.mojang.serialization.MapCodec;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.feature.SimpleSupplierStateProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTBlockStateProviderTypes {
    public static final DeferredRegister<BlockStateProviderType<?>> BLOCK_STATE_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCKSTATE_PROVIDER_TYPE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<BlockStateProviderType<?>, BlockStateProviderType<SimpleSupplierStateProvider>> SIMPLE_SUPPLIER_PROVIDER = registerProvider("simple_supplier_provider", SimpleSupplierStateProvider.CODEC);

    private static <P extends BlockStateProvider> DeferredHolder<BlockStateProviderType<?>, BlockStateProviderType<P>> registerProvider(String id, MapCodec<P> codec) {
        return BLOCK_STATE_PROVIDER_TYPES.register(id, () -> new BlockStateProviderType<>(codec));
    }
}

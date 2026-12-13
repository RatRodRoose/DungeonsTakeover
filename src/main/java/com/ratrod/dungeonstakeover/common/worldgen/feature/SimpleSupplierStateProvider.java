package com.ratrod.dungeonstakeover.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.registry.DTBlockStateProviderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;

import java.util.List;
import java.util.function.Supplier;

public class SimpleSupplierStateProvider extends BlockStateProvider {
    public static final Codec<SimpleSupplierStateProvider> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.list(BlockState.CODEC).fieldOf("states").forGetter(provider -> provider.states.get())
    ).apply(instance, states -> new SimpleSupplierStateProvider(() -> states)));
    private final Supplier<List<BlockState>> states;

    public SimpleSupplierStateProvider(Supplier<List<BlockState>> states) {
        this.states = states;
    }

    @Override
    protected BlockStateProviderType<?> type() {
        return DTBlockStateProviderTypes.SIMPLE_SUPPLIER_PROVIDER.value();
    }

    @Override
    public BlockState getState(RandomSource random, BlockPos pos) {
        List<BlockState> stateList = this.states.get();
        if (stateList.isEmpty()) {
            throw new IllegalStateException("SimpleSupplierStateProvider: No block states available");
        }
        return stateList.get(random.nextInt(stateList.size()));
    }
}
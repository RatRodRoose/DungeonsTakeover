package com.ratrod.dungeonstakeover.common.worldgen.placement_modifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.registry.DTPlacementModifierTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

import java.util.stream.Stream;

public class SurfaceCheckPlacement extends PlacementModifier {
    public static final MapCodec<SurfaceCheckPlacement> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockStateProvider.CODEC.fieldOf("state").forGetter(check -> check.provider)).apply(instance, SurfaceCheckPlacement::new)
    );

    public final BlockStateProvider provider;

    public SurfaceCheckPlacement(BlockStateProvider provider) {
        this.provider = provider;
    }

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource source, BlockPos pos) {
        return provider.getState(source, pos).equals(context.getBlockState(pos.below())) ? Stream.empty(): Stream.of(pos);
    }

    @Override
    public PlacementModifierType<?> type() {
        return DTPlacementModifierTypes.SURFACE_CHECK.get();
    }
}
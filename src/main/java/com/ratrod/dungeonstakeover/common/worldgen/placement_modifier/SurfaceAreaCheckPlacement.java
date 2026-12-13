package com.ratrod.dungeonstakeover.common.worldgen.placement_modifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.registry.DTPlacementModifierTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class SurfaceAreaCheckPlacement extends PlacementModifier {

    public static final MapCodec<SurfaceAreaCheckPlacement> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockStateProvider.CODEC.fieldOf("state").forGetter(check -> check.provider),
            BoundingBox.CODEC.fieldOf("box").forGetter(check -> check.box)).apply(instance, SurfaceAreaCheckPlacement::new)
    );

    public final BlockStateProvider provider;
    public final BoundingBox box;

    public SurfaceAreaCheckPlacement(BlockStateProvider provider, BoundingBox box) {
        this.provider = provider;
        this.box = box;
    }

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource source, BlockPos pos) {
        int maxY = context.getLevel().getMaxBuildHeight() - 1;
        int minY = context.getLevel().getMinBuildHeight() + 2 + 1;
        if (maxY < minY) return Stream.empty();

        BlockState providerState = provider.getState(source, pos);

        int x0 = pos.getX() + box.minX();
        int x1 = pos.getX() + box.maxX();
        int z0 = pos.getZ() + box.minZ();
        int z1 = pos.getZ() + box.maxZ();

        int[] cornerX = {x0, x1, x0, x1};
        int[] cornerZ = {z0, z0, z1, z1};

        int boxHeight = box.getYSpan();

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        List<Integer> validLayers = new ArrayList<>();
        for (int y = maxY; y >= minY; --y) {
            if (cornersSupported(context, cursor, providerState, cornerX, cornerZ, y)
                    && hasClearance(context, cursor, cornerX, cornerZ, y, boxHeight)) {
                validLayers.add(y);
            }
        }
        if (validLayers.isEmpty()) return Stream.empty();

        return Stream.of(pos.atY(validLayers.get(source.nextInt(validLayers.size()))));
    }

    private boolean cornersSupported(PlacementContext context, BlockPos.MutableBlockPos cursor, BlockState providerState,
                                     int[] cornerX, int[] cornerZ, int surfaceY) {
        for (int i = 0; i < 4; i++) {
            boolean matched = false;
            for (int offset = 1; offset <= 2 + 1; offset++) {
                if (matches(context.getBlockState(cursor.set(cornerX[i], surfaceY - offset, cornerZ[i])), providerState)) {
                    matched = true;
                    break;
                }
            }
            if (!matched) return false;
        }
        return true;
    }

    private boolean hasClearance(PlacementContext context, BlockPos.MutableBlockPos cursor,
                                 int[] cornerX, int[] cornerZ, int surfaceY, int boxHeight) {
        for (int i = 0; i < 4; i++) {
            for (int offset = 1; offset <= boxHeight; offset++) {
                if (!context.getBlockState(cursor.set(cornerX[i], surfaceY + offset, cornerZ[i])).isAir()) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean matches(BlockState block, BlockState providerState) {
        return block.is(providerState.getBlock());
    }

    @Override
    public PlacementModifierType<?> type() {
        return DTPlacementModifierTypes.SURFACE_AREA_CHECK.get();
    }
}
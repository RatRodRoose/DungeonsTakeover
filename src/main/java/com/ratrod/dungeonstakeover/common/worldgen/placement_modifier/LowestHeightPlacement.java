package com.ratrod.dungeonstakeover.common.worldgen.placement_modifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.registry.DTPlacementModifierTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.stream.Stream;

public class LowestHeightPlacement extends PlacementModifier {
    public static final MapCodec<LowestHeightPlacement> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                    BoundingBox.CODEC.fieldOf("box").forGetter(pick -> pick.box),
                    Codec.intRange(0, 100).fieldOf("max_y_difference").forGetter(pick -> pick.maxYDifference))
            .apply(instance, LowestHeightPlacement::new)
    );

    public final BoundingBox box;
    public final int maxYDifference;

    public LowestHeightPlacement(BoundingBox box, int maxYDifference) {
        this.box = box;
        this.maxYDifference = maxYDifference;
    }

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource source, BlockPos pos) {
        WorldGenLevel level = context.getLevel();

        int x0 = pos.getX() + box.minX();
        int x1 = pos.getX() + box.maxX();
        int z0 = pos.getZ() + box.minZ();
        int z1 = pos.getZ() + box.maxZ();

        int[] cornerX = {x0, x1, x0, x1};
        int[] cornerZ = {z0, z0, z1, z1};

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        for (int i = 0; i < 4; i++) {
            int surfaceY = findSurfaceY(level, cursor, cornerX[i], cornerZ[i], pos.getY());
            lowest = Math.min(lowest, surfaceY);
            highest = Math.max(highest, surfaceY);
        }

        if (highest - lowest > this.maxYDifference) {
            return Stream.empty();
        }

        return Stream.of(pos.atY(lowest));
    }

    private int findSurfaceY(WorldGenLevel level, BlockPos.MutableBlockPos cursor, int x, int z, int startY) {
        int minY = level.getMinBuildHeight();
        for (int y = startY; y > minY; y--) {
            if (!level.getBlockState(cursor.set(x, y, z)).isAir()) {
                return y + 1;
            }
        }
        return minY + 1;
    }

    @Override
    public PlacementModifierType<?> type() {
        return DTPlacementModifierTypes.PICK_LOWEST_HEIGHT.get();
    }
}
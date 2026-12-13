package com.ratrod.dungeonstakeover.client.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;

public final class BiomePresence {
    private BiomePresence() {
    }

    public static boolean isIn(Level level, BlockPos pos, ResourceKey<Biome> biome) {
        if (level.getBiome(pos).is(biome)) {
            return true;
        }

        BlockPos surface = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, pos);
        return pos.getY() >= surface.getY() && level.getBiome(surface).is(biome);
    }
}

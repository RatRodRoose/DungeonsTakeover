package com.ratrod.dungeonstakeover.common.worldgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;

public class SwampBoulderFeature extends Feature<NoneFeatureConfiguration> {
    public SwampBoulderFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        int minY = level.getMinBuildHeight() + 3;

        while (origin.getY() > minY && !hasGround(level, origin)) {
            origin = origin.below();
        }

        if (!hasGround(level, origin)) {
            return false;
        }

        RandomSource random = context.random();
        double baseRadius = Mth.randomBetween(random, 1.6F, 3.0F);
        int height = Mth.clamp((int) Math.round(baseRadius * Mth.randomBetween(random, 2.2F, 5.0F)), 5, 17);

        if (overlapsStructure(level, origin, Mth.ceil(baseRadius) + 5)) {
            return false;
        }

        ImprovedNoise noise = new ImprovedNoise(random);
        double noiseScale = Mth.randomBetween(random, 0.3F, 0.6F);

        placeRock(level, random, noise, origin, 0.0D, 0.0D, baseRadius, height, noiseScale);

        int shards = random.nextInt(3);

        for (int i = 0; i < shards; i++) {
            double angle = random.nextFloat() * Mth.TWO_PI;
            double distance = baseRadius * Mth.randomBetween(random, 0.7F, 1.6F);
            double shardRadius = Mth.randomBetween(random, 0.7F, 1.5F);
            int shardHeight = Math.max(2, Math.round(height * Mth.randomBetween(random, 0.3F, 0.65F)));

            placeRock(level, random, noise, origin, Math.cos(angle) * distance, Math.sin(angle) * distance, shardRadius, shardHeight, noiseScale * 1.4D);
        }

        return true;
    }

    private static void placeRock(WorldGenLevel level, RandomSource random, ImprovedNoise noise, BlockPos origin, double centreX, double centreZ, double baseRadius, int height, double noiseScale) {
        double taper = 1.0D + (double) height / 16.0D;
        double leanAngle = random.nextFloat() * Mth.TWO_PI;
        double lean = height * Mth.randomBetween(random, 0.05F, 0.3F);
        double leanX = Math.cos(leanAngle) * lean;
        double leanZ = Math.sin(leanAngle) * lean;
        int reach = Mth.ceil((baseRadius + 0.75D) * 1.55D) + 1;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int y = -1; y <= height; y++) {
            double fraction = Math.max(0.0D, (double) y / height);
            double layerRadius = baseRadius * Math.pow(1.0D - fraction, taper) + (y <= 1 ? 0.75D : 0.0D);

            if (layerRadius <= 0.05D) {
                break;
            }

            double limit = layerRadius * 1.55D;
            double axisX = centreX + leanX * fraction;
            double axisZ = centreZ + leanZ * fraction;

            for (int dx = -reach; dx <= reach; dx++) {
                for (int dz = -reach; dz <= reach; dz++) {
                    double offsetX = dx - axisX;
                    double offsetZ = dz - axisZ;
                    double distance = Math.sqrt(offsetX * offsetX + offsetZ * offsetZ);

                    if (distance > limit) {
                        continue;
                    }

                    int worldX = origin.getX() + dx;
                    int worldY = origin.getY() + y;
                    int worldZ = origin.getZ() + dz;
                    double radius = layerRadius * (1.0D + 0.55D * jaggedness(noise, worldX, worldY, worldZ, noiseScale));

                    if (distance > radius) {
                        continue;
                    }

                    level.setBlock(pos.set(worldX, worldY, worldZ), blockFor(random, radius - distance, fraction), 3);
                }
            }
        }
    }

    private static double jaggedness(ImprovedNoise noise, double x, double y, double z, double scale) {
        double scaledX = x * scale;
        double scaledY = y * scale;
        double scaledZ = z * scale;

        return noise.noise(scaledX, scaledY, scaledZ) * 0.65D + noise.noise(scaledX * 2.7D, scaledY * 2.7D, scaledZ * 2.7D) * 0.35D;
    }

    private static BlockState blockFor(RandomSource random, double depthFromSurface, double heightFraction) {
        if (depthFromSurface > 1.15D) {
            return Blocks.STONE.defaultBlockState();
        }

        return random.nextFloat() < (heightFraction < 0.4D ? 0.45F : 0.15F) ? Blocks.MOSSY_COBBLESTONE.defaultBlockState() : Blocks.COBBLESTONE.defaultBlockState();
    }

    private static boolean hasGround(WorldGenLevel level, BlockPos origin) {
        BlockState below = level.getBlockState(origin.below());

        return !below.isAir() && below.getFluidState().isEmpty();
    }

    private static boolean overlapsStructure(WorldGenLevel level, BlockPos origin, int radius) {
        int minChunkX = SectionPos.blockToSectionCoord(origin.getX() - radius);
        int maxChunkX = SectionPos.blockToSectionCoord(origin.getX() + radius);
        int minChunkZ = SectionPos.blockToSectionCoord(origin.getZ() - radius);
        int maxChunkZ = SectionPos.blockToSectionCoord(origin.getZ() + radius);

        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                if (level.hasChunk(chunkX, chunkZ) && !level.getChunk(chunkX, chunkZ).getAllReferences().isEmpty()) {
                    return true;
                }
            }
        }

        return false;
    }
}

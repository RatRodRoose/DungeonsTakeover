package com.ratrod.dungeonstakeover.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.ratrod.dungeonstakeover.common.worldgen.feature.configuration.NBTFeatureConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.Optional;

public class NBTFeature extends Feature<NBTFeatureConfiguration> {

    public NBTFeature(Codec<NBTFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NBTFeatureConfiguration> featurePlaceContext) {
        WorldGenLevel level = featurePlaceContext.level();

        if (level.isClientSide()) return false;

        NBTFeatureConfiguration config = featurePlaceContext.config();
        Optional<StructureTemplate> treeTemplate = level.getServer().getStructureManager().get(config.template().left().get());

        if (treeTemplate.isEmpty()) return false;

        BlockPos origin = featurePlaceContext.origin();
        Vec3i size = treeTemplate.get().getSize();
        Rotation rotation = randomRotation(featurePlaceContext.random());

        BoundingBox featureBox = calculateBoundingBox(origin, size, rotation);

        if (exceedsWriteRadius(level, featureBox)) return false;

        if (intersectsWithAnyStructure(level, featureBox)) {
            return false;
        }

        if (origin.getY() + size.getY() > level.getMaxBuildHeight()) return false;

        BlockPos placementOrigin = origin.below(config.groundLevel());
        if (placementOrigin.getY() < level.getMinBuildHeight()) return false;

        RandomSource random = featurePlaceContext.random();
        StructurePlaceSettings settings = new StructurePlaceSettings();

        settings.setRotationPivot(new BlockPos(size.getX() / 2, 0, size.getZ() / 2));
        settings.setRotation(rotation);

        if (config.processors().isPresent()) {
            config.processors().get().list().forEach(structureProcessor -> settings.addProcessor(structureProcessor));
        }

        treeTemplate.get().placeInWorld(level, placementOrigin, placementOrigin, settings, random, 2);

        return true;
    }

    private Rotation randomRotation(RandomSource random) {
        return switch (random.nextInt(4)) {
            case 0 -> Rotation.NONE;
            case 1 -> Rotation.CLOCKWISE_90;
            case 2 -> Rotation.CLOCKWISE_180;
            default -> Rotation.COUNTERCLOCKWISE_90;
        };
    }

    private BoundingBox calculateBoundingBox(BlockPos origin, Vec3i size, Rotation rotation) {
        int x = size.getX();
        int z = size.getZ();

        if (rotation == Rotation.CLOCKWISE_90 || rotation == Rotation.COUNTERCLOCKWISE_90) {
            int temp = x;
            x = z;
            z = temp;
        }

        return new BoundingBox(origin.getX(), origin.getY(), origin.getZ(), origin.getX() + x - 1, origin.getY() + size.getY() - 1, origin.getZ() + z - 1);
    }

    private boolean exceedsWriteRadius(WorldGenLevel level, BoundingBox featureBox) {
        if (!(level instanceof WorldGenRegion region)) return false;

        ChunkPos center = region.getCenter();
        int minChunkX = (featureBox.minX() - 1) >> 4;
        int minChunkZ = (featureBox.minZ() - 1) >> 4;
        int maxChunkX = (featureBox.maxX() + 1) >> 4;
        int maxChunkZ = (featureBox.maxZ() + 1) >> 4;

        return minChunkX < center.x - 1 || maxChunkX > center.x + 1 || minChunkZ < center.z - 1 || maxChunkZ > center.z + 1;
    }

    private boolean intersectsWithAnyStructure(WorldGenLevel level, BoundingBox featureBox) {
        int minChunkX = featureBox.minX() >> 4;
        int minChunkZ = featureBox.minZ() >> 4;
        int maxChunkX = featureBox.maxX() >> 4;
        int maxChunkZ = featureBox.maxZ() >> 4;

        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                if (!level.hasChunk(chunkX, chunkZ)) continue;
                if (!level.getChunk(chunkX, chunkZ).getAllReferences().isEmpty()) return true;
            }
        }

        return false;
    }
}
package com.ratrod.dungeonstakeover.common.worldgen.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.registry.DTStructurePlacements;
import net.minecraft.core.Vec3i;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;

import java.util.Optional;

public class MinimumSpawnSpreadPlacement extends RandomSpreadStructurePlacement {
    public static final MapCodec<MinimumSpawnSpreadPlacement> CODEC = RecordCodecBuilder.<MinimumSpawnSpreadPlacement>mapCodec(instance -> instance.group(
                    Vec3i.offsetCodec(16).optionalFieldOf("locate_offset", Vec3i.ZERO).forGetter(MinimumSpawnSpreadPlacement::locateOffset),
                    FrequencyReductionMethod.CODEC.optionalFieldOf("frequency_reduction_method", FrequencyReductionMethod.DEFAULT).forGetter(MinimumSpawnSpreadPlacement::frequencyReductionMethod),
                    Codec.floatRange(0.0F, 1.0F).optionalFieldOf("frequency", 1.0F).forGetter(MinimumSpawnSpreadPlacement::frequency),
                    ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(MinimumSpawnSpreadPlacement::salt),
                    ExclusionZone.CODEC.optionalFieldOf("exclusion_zone").forGetter(MinimumSpawnSpreadPlacement::exclusionZone),
                    Codec.intRange(0, 4096).fieldOf("spacing").forGetter(MinimumSpawnSpreadPlacement::spacing),
                    Codec.intRange(0, 4096).fieldOf("separation").forGetter(MinimumSpawnSpreadPlacement::separation),
                    RandomSpreadType.CODEC.optionalFieldOf("spread_type", RandomSpreadType.LINEAR).forGetter(MinimumSpawnSpreadPlacement::spreadType),
                    Codec.intRange(0, 30000000).optionalFieldOf("min_distance", 500).forGetter(MinimumSpawnSpreadPlacement::minDistance)
            )
            .apply(instance, MinimumSpawnSpreadPlacement::new))
            .validate(MinimumSpawnSpreadPlacement::validate);

    public static final StructurePlacementType<MinimumSpawnSpreadPlacement> TYPE = () -> CODEC;

    private final int minDistance;

    public MinimumSpawnSpreadPlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone, int spacing, int separation, RandomSpreadType spreadType, int minDistance) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone, spacing, separation, spreadType);
        this.minDistance = minDistance;
    }

    public int minDistance() {
        return this.minDistance;
    }

    @Override
    public boolean applyAdditionalChunkRestrictions(int regionX, int regionZ, long levelSeed) {
        return super.applyAdditionalChunkRestrictions(regionX, regionZ, levelSeed) && this.isBeyondMinimumDistance(regionX, regionZ);
    }

    @Override
    public StructurePlacementType<?> type() {
        return DTStructurePlacements.MIN_DISTANCE_SPREAD.get();
    }

    private boolean isBeyondMinimumDistance(int chunkX, int chunkZ) {
        long blockX = (long) chunkX * 16 + 8;
        long blockZ = (long) chunkZ * 16 + 8;

        return blockX * blockX + blockZ * blockZ >= (long) this.minDistance * this.minDistance;
    }

    private static DataResult<MinimumSpawnSpreadPlacement> validate(MinimumSpawnSpreadPlacement placement) {
        return placement.spacing() <= placement.separation()
                ? DataResult.error(() -> "Spacing has to be larger than separation")
                : DataResult.success(placement);
    }
}
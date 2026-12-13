package com.ratrod.dungeonstakeover.common.worldgen.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.common.worldgen.density_function.DensityFunctionBinding;
import com.ratrod.dungeonstakeover.registry.DTDensityFunctions;
import com.ratrod.dungeonstakeover.registry.DTStructureTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class DTFlatJigsawStructure extends Structure {
    public static final MapCodec<DTFlatJigsawStructure> CODEC = RecordCodecBuilder.<DTFlatJigsawStructure>mapCodec(instance -> instance.group(
            settingsCodec(instance),
            StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(structure -> structure.startPool),
            ResourceLocation.CODEC.optionalFieldOf("start_jigsaw_name").forGetter(structure -> structure.startJigsawName),
            Codec.intRange(0, 7).fieldOf("size").forGetter(structure -> structure.maxDepth),
            HeightProvider.CODEC.fieldOf("start_height").forGetter(structure -> structure.startHeight),
            Codec.BOOL.fieldOf("use_expansion_hack").forGetter(structure -> structure.useExpansionHack),
            Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> structure.projectStartToHeightmap),
            Codec.intRange(1, 128).fieldOf("max_distance_from_center").forGetter(structure -> structure.maxDistanceFromCenter),
            ResourceKey.codec(Registries.BIOME).optionalFieldOf("biome").forGetter(structure -> structure.biome),
            Codec.intRange(0, 64).optionalFieldOf("biome_margin", 16).forGetter(structure -> structure.biomeMargin),
            Codec.intRange(0, 8).optionalFieldOf("search_radius", 0).forGetter(structure -> structure.searchRadius),
            Codec.intRange(0, 48).optionalFieldOf("flat_radius", 24).forGetter(structure -> structure.flatRadius),
            Codec.doubleRange(0.0, 4.0).optionalFieldOf("mask_spread", 0.05).forGetter(structure -> structure.maskSpread)
    ).apply(instance, DTFlatJigsawStructure::new)).validate(DTFlatJigsawStructure::validate);

    public static final StructureType<DTFlatJigsawStructure> TYPE = () -> CODEC;

    private final Holder<StructureTemplatePool> startPool;
    private final Optional<ResourceLocation> startJigsawName;
    private final int maxDepth;
    private final HeightProvider startHeight;
    private final boolean useExpansionHack;
    private final Optional<Heightmap.Types> projectStartToHeightmap;
    private final int maxDistanceFromCenter;
    private final Optional<ResourceKey<Biome>> biome;
    private final int biomeMargin;
    private final int searchRadius;
    private final int flatRadius;
    private final double maskSpread;

    public DTFlatJigsawStructure(StructureSettings settings, Holder<StructureTemplatePool> startPool, Optional<ResourceLocation> startJigsawName, int maxDepth, HeightProvider startHeight, boolean useExpansionHack, Optional<Heightmap.Types> projectStartToHeightmap, int maxDistanceFromCenter, Optional<ResourceKey<Biome>> biome, int biomeMargin, int searchRadius, int flatRadius, double maskSpread) {
        super(settings);
        this.startPool = startPool;
        this.startJigsawName = startJigsawName;
        this.maxDepth = maxDepth;
        this.startHeight = startHeight;
        this.useExpansionHack = useExpansionHack;
        this.projectStartToHeightmap = projectStartToHeightmap;
        this.maxDistanceFromCenter = maxDistanceFromCenter;
        this.biome = biome;
        this.biomeMargin = biomeMargin;
        this.searchRadius = searchRadius;
        this.flatRadius = flatRadius;
        this.maskSpread = maskSpread;
    }

    @Override
    public StructureType<?> type() {
        return DTStructureTypes.FLAT_JIGSAW.get();
    }

    @Override
    public BoundingBox adjustBoundingBox(BoundingBox boundingBox) {
        int vertical = this.terrainAdaptation() == TerrainAdjustment.NONE ? 0 : 12;
        int horizontal = this.biome.isEmpty() ? vertical : Math.max(this.biomeMargin, vertical);
        return horizontal == 0 && vertical == 0 ? boundingBox : boundingBox.inflatedBy(horizontal, vertical, horizontal);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        return this.addPieces(this.snap(context));
    }

    @Override
    public Optional<GenerationStub> findValidGenerationPoint(GenerationContext context) {
        return this.findGenerationPoint(context).filter(stub -> validBiomeAt(context, gatePos(context, stub)));
    }

    private static BlockPos gatePos(GenerationContext context, GenerationStub stub) {
        ChunkPos chunkPos = context.chunkPos();
        return new BlockPos(chunkPos.getMiddleBlockX(), stub.position().getY(), chunkPos.getMiddleBlockZ());
    }

    private static boolean validBiomeAt(GenerationContext context, BlockPos pos) {
        return context.validBiome().test(biomeAt(context, pos.getX(), pos.getY(), pos.getZ()));
    }

    private static Holder<Biome> biomeAt(GenerationContext context, int blockX, int blockY, int blockZ) {
        return context.biomeSource().getNoiseBiome(QuartPos.fromBlock(blockX), QuartPos.fromBlock(blockY), QuartPos.fromBlock(blockZ), context.randomState().sampler());
    }

    private static DensityFunction densityFunction(GenerationContext context, ResourceKey<DensityFunction> function) {
        return context.registryAccess().registryOrThrow(Registries.DENSITY_FUNCTION)
                .getOptional(function)
                .map(density -> DensityFunctionBinding.bind(density, context.randomState()))
                .orElse(null);
    }

    private Optional<GenerationStub> addPieces(GenerationContext context) {
        int y = this.startHeight.sample(context.random(), new WorldGenerationContext(context.chunkGenerator(), context.heightAccessor()));
        BlockPos blockPos = new BlockPos(context.chunkPos().getMinBlockX(), y, context.chunkPos().getMinBlockZ());
        return JigsawPlacement.addPieces(context, this.startPool, this.startJigsawName, this.maxDepth, blockPos, this.useExpansionHack, this.projectStartToHeightmap, this.maxDistanceFromCenter, PoolAliasLookup.EMPTY, JigsawStructure.DEFAULT_DIMENSION_PADDING, JigsawStructure.DEFAULT_LIQUID_SETTINGS);
    }

    private GenerationContext snap(GenerationContext context) {
        if (this.searchRadius <= 0) {
            return context;
        }

        DensityFunction mask = densityFunction(context, DTDensityFunctions.SOGGY_SWAMP_MASK);

        if (mask == null) {
            return context;
        }

        ChunkGenerator generator = context.chunkGenerator();
        RandomState randomState = context.randomState();
        List<Candidate> candidates = new ArrayList<>();

        for (int x = -this.searchRadius; x <= this.searchRadius; x++) {
            for (int z = -this.searchRadius; z <= this.searchRadius; z++) {
                int chunkX = context.chunkPos().x + x;
                int chunkZ = context.chunkPos().z + z;
                int blockX = chunkX << 4;
                int blockZ = chunkZ << 4;
                int surface = generator.getBaseHeight(blockX, blockZ, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), randomState);

                if (!context.validBiome().test(biomeAt(context, blockX, surface, blockZ))) {
                    continue;
                }

                double value = mask.compute(new DensityFunction.SinglePointContext(blockX, surface, blockZ));
                candidates.add(new Candidate(chunkX, chunkZ, blockX, blockZ, value));
            }
        }

        if (candidates.isEmpty()) {
            return context;
        }

        candidates.sort(Comparator.comparingDouble(Candidate::mask).reversed());
        double best = candidates.get(0).mask();
        List<Candidate> central = new ArrayList<>();

        for (Candidate candidate : candidates) {
            if (candidate.mask() < best - this.maskSpread) {
                break;
            }

            central.add(candidate);
        }

        Candidate chosen = central.get(0);
        int chosenRelief = Integer.MAX_VALUE;

        for (Candidate candidate : central) {
            int relief = this.relief(context, candidate.blockX(), candidate.blockZ());

            if (relief < chosenRelief) {
                chosen = candidate;
                chosenRelief = relief;
            }
        }

        return new GenerationContext(context.registryAccess(), context.chunkGenerator(), context.biomeSource(), context.randomState(), context.structureTemplateManager(), context.seed(), new ChunkPos(chosen.chunkX(), chosen.chunkZ()), context.heightAccessor(), context.validBiome());
    }

    private int relief(GenerationContext context, int blockX, int blockZ) {
        if (this.flatRadius <= 0) {
            return 0;
        }

        int step = Math.max(1, this.flatRadius / 2);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int x = -this.flatRadius; x <= this.flatRadius; x += step) {
            for (int z = -this.flatRadius; z <= this.flatRadius; z += step) {
                int height = context.chunkGenerator().getBaseHeight(blockX + x, blockZ + z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
                min = Math.min(min, height);
                max = Math.max(max, height);
            }
        }

        return max - min;
    }

    @Override
    public void afterPlace(WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator, RandomSource random, BoundingBox box, ChunkPos chunkPos, PiecesContainer container) {
        if (this.biome.isEmpty()) {
            return;
        }

        int columns = this.forcedColumns(container.calculateBoundingBox(), chunkPos);

        if (columns == 0) {
            return;
        }

        ChunkAccess chunk = level.getChunk(chunkPos.x, chunkPos.z, ChunkStatus.EMPTY, false);

        if (chunk == null) {
            return;
        }

        Holder<Biome> forcedBiome = level.registryAccess().registryOrThrow(Registries.BIOME).getHolderOrThrow(this.biome.get());

        for (int sectionY = chunk.getMinSection(); sectionY < chunk.getMaxSection(); sectionY++) {
            LevelChunkSection section = chunk.getSection(chunk.getSectionIndexFromSectionY(sectionY));
            PalettedContainerRO<Holder<Biome>> biomes = section.getBiomes();

            if (biomes instanceof PalettedContainer<?>) {
                forceBiomes(biomes, columns, forcedBiome);
            }
        }
    }

    private int forcedColumns(BoundingBox footprint, ChunkPos chunkPos) {
        int minX = chunkPos.getMinBlockX();
        int minZ = chunkPos.getMinBlockZ();
        int columns = 0;

        for (int x = 0; x < 4; x++) {
            for (int z = 0; z < 4; z++) {
                if (this.contains(footprint, minX + (x << 2), minZ + (z << 2))) {
                    columns |= 1 << ((x << 2) | z);
                }
            }
        }

        return columns;
    }

    @SuppressWarnings("unchecked")
    private static void forceBiomes(PalettedContainerRO<Holder<Biome>> container, int columns, Holder<Biome> forcedBiome) {
        if (!(container instanceof PalettedContainer)) {
            return;
        }

        PalettedContainer<Holder<Biome>> biomes = (PalettedContainer<Holder<Biome>>) container;

        for (int x = 0; x < 4; x++) {
            for (int z = 0; z < 4; z++) {
                if ((columns & (1 << ((x << 2) | z))) == 0) {
                    continue;
                }

                for (int y = 0; y < 4; y++) {
                    if (biomes.get(x, y, z) != forcedBiome) {
                        biomes.getAndSetUnchecked(x, y, z, forcedBiome);
                    }
                }
            }
        }
    }

    private boolean contains(BoundingBox footprint, int blockX, int blockZ) {
        int outsideX = Math.max(footprint.minX() - blockX, blockX - footprint.maxX());
        int outsideZ = Math.max(footprint.minZ() - blockZ, blockZ - footprint.maxZ());

        if (outsideX <= 0 && outsideZ <= 0) {
            return true;
        }

        if (this.biomeMargin <= 0) {
            return false;
        }

        int x = Math.max(outsideX, 0);
        int z = Math.max(outsideZ, 0);
        return x * x + z * z <= this.biomeMargin * this.biomeMargin;
    }

    private static DataResult<DTFlatJigsawStructure> validate(DTFlatJigsawStructure structure) {
        int adaptation = structure.terrainAdaptation() == TerrainAdjustment.NONE ? 0 : 12;
        int reach = structure.maxDistanceFromCenter + adaptation;
        return reach > 128 ? DataResult.error(() -> "Structure size including terrain adaptation must not exceed 128") : DataResult.success(structure);
    }

    private record Candidate(int chunkX, int chunkZ, int blockX, int blockZ, double mask) {
    }
}

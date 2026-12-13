package com.ratrod.dungeonstakeover.common.worldgen.biome.definition;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.biome.BiomeCondition;
import com.ratrod.dungeonstakeover.common.worldgen.biome.ClimateParameter;
import com.ratrod.dungeonstakeover.common.worldgen.density_function.DensityFunctionBinding;
import com.ratrod.dungeonstakeover.registry.DTBiomeDefinitions;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class BiomeDefinitions {
    private static final Object LOCK = new Object();
    private static final ThreadLocal<Boolean> MATCHING = ThreadLocal.withInitial(() -> Boolean.FALSE);
    private static final Map<ResourceKey<Level>, Map<SurfaceRules.RuleSource, SurfaceRules.RuleSource>> SURFACE_RULES = new HashMap<>();

    private static volatile RegistryAccess access;
    private static volatile Map<BiomeSource, ResourceKey<Level>> sources = Map.of();
    private static volatile Map<ChunkGenerator, ResourceKey<Level>> generators = Map.of();
    private static volatile Map<ResourceKey<Level>, RandomState> randomStates = Map.of();
    private static volatile Snapshot snapshot;
    private static volatile NoiseFallback noiseFallback;
    private static volatile long seed;
    private static volatile boolean unresolvedLogged;

    private BiomeDefinitions() {
    }

    public static void capture(MinecraftServer pServer) {
        RegistryAccess currentAccess = pServer.registryAccess();
        Map<BiomeSource, ResourceKey<Level>> foundSources = new IdentityHashMap<>();
        Map<ChunkGenerator, ResourceKey<Level>> foundGenerators = new IdentityHashMap<>();
        Map<ResourceKey<Level>, RandomState> foundStates = new HashMap<>();
        for (Map.Entry<ResourceKey<LevelStem>, LevelStem> entry : currentAccess.registryOrThrow(Registries.LEVEL_STEM).entrySet()) {
            ChunkGenerator generator = entry.getValue().generator();
            if (generator == null) {
                continue;
            }
            ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION, entry.getKey().location());
            foundGenerators.put(generator, dimension);
            registerTree(foundSources, generator.getBiomeSource(), dimension);
        }
        ServerLevel overworld = pServer.overworld();
        for (ServerLevel level : pServer.getAllLevels()) {
            ChunkGenerator generator = level.getChunkSource().getGenerator();
            foundGenerators.put(generator, level.dimension());
            registerTree(foundSources, generator.getBiomeSource(), level.dimension());
            foundStates.put(level.dimension(), level.getChunkSource().randomState());
        }
        long currentSeed = overworld == null ? pServer.getWorldData().worldGenOptions().seed() : overworld.getSeed();
        synchronized (LOCK) {
            sources = foundSources;
            generators = foundGenerators;
            randomStates = foundStates;
            access = currentAccess;
            noiseFallback = null;
            unresolvedLogged = false;
            seed = currentSeed;
            SURFACE_RULES.clear();
            snapshot = null;
            compile();
        }
    }

    public static void captureLevel(ServerLevel pLevel) {
        ChunkGenerator generator = pLevel.getChunkSource().getGenerator();
        RegistryAccess currentAccess = pLevel.getServer().registryAccess();
        synchronized (LOCK) {
            Map<BiomeSource, ResourceKey<Level>> foundSources = new IdentityHashMap<>(sources);
            registerTree(foundSources, generator.getBiomeSource(), pLevel.dimension());
            Map<ChunkGenerator, ResourceKey<Level>> foundGenerators = new IdentityHashMap<>(generators);
            foundGenerators.put(generator, pLevel.dimension());
            Map<ResourceKey<Level>, RandomState> foundStates = new HashMap<>(randomStates);
            foundStates.put(pLevel.dimension(), pLevel.getChunkSource().randomState());
            sources = foundSources;
            generators = foundGenerators;
            randomStates = foundStates;
            access = currentAccess;
            noiseFallback = null;
            unresolvedLogged = false;
            seed = pLevel.getSeed();
            SURFACE_RULES.clear();
            snapshot = null;
            compile();
        }
    }

    public static void clear() {
        synchronized (LOCK) {
            sources = Map.of();
            generators = Map.of();
            randomStates = Map.of();
            access = null;
            snapshot = null;
            noiseFallback = null;
            seed = 0L;
            unresolvedLogged = false;
            SURFACE_RULES.clear();
        }
    }

    public static void ensureCompiled() {
        if (access == null) {
            return;
        }
        synchronized (LOCK) {
            if (snapshot == null) {
                compile();
            }
        }
    }

    public static Holder<Biome> resolve(BiomeSource pSource, int pX, int pY, int pZ, Climate.Sampler pSampler) {
        Snapshot current = snapshot;
        if (current == null) {
            return null;
        }
        List<CompiledDefinition> candidates = current.definitionsOf(dimensionOf(current, pSource));
        if (candidates == null) {
            return null;
        }
        Climate.TargetPoint point = null;
        DensityFunction.FunctionContext context = null;
        for (int i = 0; i < candidates.size(); i++) {
            List<Compiled> conditions = candidates.get(i).conditions();
            boolean matched = true;
            for (int j = 0; j < conditions.size(); j++) {
                Compiled condition = conditions.get(j);
                if (condition.function() == null) {
                    if (point == null) {
                        point = pSampler.sample(pX, pY, pZ);
                    }
                } else if (context == null) {
                    context = new DensityFunction.SinglePointContext(pX << 2, pY << 2, pZ << 2);
                }
                if (!condition.test(point, context)) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return candidates.get(i).biome();
            }
        }
        return null;
    }

    public static Set<Holder<Biome>> extendPossibleBiomes(BiomeSource pSource, Set<Holder<Biome>> pOriginal) {
        Snapshot current = snapshot;
        if (current == null || current.biomes.isEmpty()) {
            return pOriginal;
        }
        return current.extend(pSource, pOriginal);
    }

    public static SurfaceRules.RuleSource applySurfaceRules(ChunkGenerator pGenerator, SurfaceRules.RuleSource pOriginal) {
        if (pOriginal == null) {
            return null;
        }
        ResourceKey<Level> dimension = generatorDimensionOf(pGenerator);
        if (dimension == null) {
            return pOriginal;
        }
        synchronized (LOCK) {
            return SURFACE_RULES.computeIfAbsent(dimension, pKey -> new IdentityHashMap<>()).computeIfAbsent(pOriginal, pRule -> wrapSurfaceRules(dimension, pRule));
        }
    }

    private static SurfaceRules.RuleSource wrapSurfaceRules(ResourceKey<Level> pDimension, SurfaceRules.RuleSource pOriginal) {
        List<SurfaceRules.RuleSource> rules = new ArrayList<>();
        for (BiomeDefinition definition : DTBiomeDefinitions.ALL) {
            if (definition.isEnabled() && definition.dimension().equals(pDimension) && definition.surface().isPresent()) {
                rules.add(definition.surface().get());
            }
        }
        if (rules.isEmpty()) {
            return pOriginal;
        }
        rules.add(pOriginal);
        return SurfaceRules.sequence(rules.toArray(SurfaceRules.RuleSource[]::new));
    }

    private static void compile() {
        RegistryAccess currentAccess = access;
        if (currentAccess == null) {
            return;
        }
        List<BiomeDefinition> definitions = DTBiomeDefinitions.ALL.stream().filter(BiomeDefinition::isEnabled).toList();
        if (definitions.isEmpty()) {
            snapshot = new Snapshot(currentAccess, Map.of(), Map.of());
            return;
        }
        Registry<Biome> biomes = currentAccess.registryOrThrow(Registries.BIOME);
        Registry<DensityFunction> densityFunctions = currentAccess.registryOrThrow(Registries.DENSITY_FUNCTION);
        Map<ResourceKey<Level>, List<CompiledDefinition>> grouped = new HashMap<>();
        for (BiomeDefinition definition : definitions) {
            Optional<Holder.Reference<Biome>> biome = biomes.getHolder(definition.biome());
            if (biome.isEmpty()) {
                DungeonsTakeover.LOGGER.error("Biome definition calls unknown biome {}", definition.biome().location());
                continue;
            }
            RandomState state = stateFor(definition.dimension());
            if (state == null) {
                DungeonsTakeover.LOGGER.error("No random state available for {}, its biome definition {} will be ignored", definition.dimension().location(), definition.biome().location());
                continue;
            }
            List<Compiled> conditions = conditions(definition, densityFunctions, state);
            if (conditions == null) {
                continue;
            }
            grouped.computeIfAbsent(definition.dimension(), pKey -> new ArrayList<>())
                    .add(new CompiledDefinition(biome.get(), List.copyOf(conditions)));
        }
        Map<ResourceKey<Level>, List<CompiledDefinition>> byDimension = new HashMap<>();
        Map<ResourceKey<Level>, Set<Holder<Biome>>> biomesByDimension = new HashMap<>();
        grouped.forEach((pDimension, pDefinitions) -> {
            Set<Holder<Biome>> biomeDefinitions = new HashSet<>();
            for (CompiledDefinition definition : pDefinitions) {
                biomeDefinitions.add(definition.biome());
            }
            byDimension.put(pDimension, List.copyOf(pDefinitions));
            biomesByDimension.put(pDimension, Set.copyOf(biomeDefinitions));
        });
        snapshot = new Snapshot(currentAccess, Map.copyOf(byDimension), Map.copyOf(biomesByDimension));
    }

    private static List<Compiled> conditions(BiomeDefinition pDefinition, Registry<DensityFunction> pFunctions, RandomState pState) {
        List<Compiled> conditions = new ArrayList<>(pDefinition.conditions().size());
        for (BiomeCondition condition : pDefinition.conditions()) {
            if (condition instanceof BiomeCondition.ClimateCondition climate) {
                conditions.add(new Compiled(climate.axis(), null, climate.min(), climate.max()));
                continue;
            }
            if (condition instanceof BiomeCondition.NoiseCondition noise) {
                Optional<DensityFunction> function = pFunctions.getOptional(noise.function());
                if (function.isEmpty()) {
                    DungeonsTakeover.LOGGER.error("Unknown density function {} in biome definition for {}", noise.function().location(), pDefinition.biome().location());
                    return null;
                }
                conditions.add(new Compiled(null, DensityFunctionBinding.bind(function.get(), pState), noise.min(), noise.max()));
            }
        }
        conditions.sort(Comparator.comparingInt(pCondition -> pCondition.function() == null ? 1 : 0));
        return conditions;
    }

    private static RandomState stateFor(ResourceKey<Level> pDimension) {
        RandomState state = randomStates.get(pDimension);
        if (state != null) {
            return state;
        }
        return fallbackState();
    }

    private static RandomState fallbackState() {
        RegistryAccess currentAccess = access;
        if (currentAccess == null) {
            return null;
        }
        long currentSeed = seed;
        NoiseFallback cached = noiseFallback;
        if (cached != null && cached.access() == currentAccess && cached.seed() == currentSeed) {
            return cached.state();
        }
        synchronized (LOCK) {
            if (noiseFallback == null || noiseFallback.access() != currentAccess || noiseFallback.seed() != currentSeed) {
                MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
                RandomState state = null;
                if (server != null && server.registryAccess() == currentAccess) {
                    ServerLevel overworld = server.overworld();
                    if (overworld != null) {
                        state = overworld.getChunkSource().randomState();
                    }
                }
                if (state == null) {
                    NoiseGeneratorSettings settings = currentAccess.registryOrThrow(Registries.NOISE_SETTINGS).getOrThrow(NoiseGeneratorSettings.OVERWORLD);
                    state = RandomState.create(settings, currentAccess.registryOrThrow(Registries.NOISE).asLookup(), currentSeed);
                }
                noiseFallback = new NoiseFallback(currentAccess, currentSeed, state);
            }
            return noiseFallback.state();
        }
    }

    private static ResourceKey<Level> dimensionOf(Snapshot pSnapshot, BiomeSource pSource) {
        ResourceKey<Level> dimension = sources.get(pSource);
        if (dimension != null) {
            return dimension;
        }
        synchronized (LOCK) {
            if (pSnapshot.dimensions.containsKey(pSource)) {
                return pSnapshot.dimensions.get(pSource);
            }
        }
        ResourceKey<Level> resolved = resolveDimension(pSource);
        synchronized (LOCK) {
            pSnapshot.dimensions.put(pSource, resolved);
        }
        if (resolved == null && !unresolvedLogged) {
            unresolvedLogged = true;
            DungeonsTakeover.LOGGER.error("Could not find a dimension for {}, its biome definitions will be ignored.", pSource.getClass().getName());
        }
        return resolved;
    }

    private static ResourceKey<Level> generatorDimensionOf(ChunkGenerator pGenerator) {
        ResourceKey<Level> dimension = generators.get(pGenerator);
        if (dimension != null) {
            return dimension;
        }
        BiomeSource source = pGenerator.getBiomeSource();
        if (source != null) {
            dimension = dimensionOfSource(source);
            if (dimension != null) {
                return dimension;
            }
        }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        capture(server);
        dimension = generators.get(pGenerator);
        if (dimension != null) {
            return dimension;
        }
        BiomeSource live = pGenerator.getBiomeSource();
        return live == null ? null : dimensionOfSource(live);
    }

    private static ResourceKey<Level> dimensionOfSource(BiomeSource pSource) {
        ResourceKey<Level> dimension = sources.get(pSource);
        if (dimension != null) {
            return dimension;
        }
        Snapshot current = snapshot;
        return current == null ? resolveDimension(pSource) : dimensionOf(current, pSource);
    }

    private static ResourceKey<Level> resolveDimension(BiomeSource pSource) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null && server.registryAccess() != access) {
            capture(server);
            ResourceKey<Level> dimension = sources.get(pSource);
            if (dimension != null) {
                return dimension;
            }
        }
        return dimensionByBiomes(pSource);
    }

    private static ResourceKey<Level> dimensionByBiomes(BiomeSource pSource) {
        if (MATCHING.get()) {
            return null;
        }
        MATCHING.set(Boolean.TRUE);
        try {
            Set<Holder<Biome>> candidate = pSource.possibleBiomes();
            if (candidate.isEmpty()) {
                return null;
            }
            ResourceKey<Level> match = null;
            for (Map.Entry<BiomeSource, ResourceKey<Level>> entry : sources.entrySet()) {
                Set<Holder<Biome>> known;
                try {
                    known = entry.getKey().possibleBiomes();
                } catch (RuntimeException pException) {
                    continue;
                }
                if (!known.equals(candidate)) {
                    continue;
                }
                if (match != null && !match.equals(entry.getValue())) {
                    return null;
                }
                match = entry.getValue();
            }
            return match;
        } catch (RuntimeException pException) {
            return null;
        } finally {
            MATCHING.set(Boolean.FALSE);
        }
    }

    private static void registerTree(Map<BiomeSource, ResourceKey<Level>> pMap, BiomeSource pSource, ResourceKey<Level> pDimension) {
        registerTree(pMap, Collections.newSetFromMap(new IdentityHashMap<>()), pSource, pDimension, 0);
    }

    private static void registerTree(Map<BiomeSource, ResourceKey<Level>> pMap, Set<BiomeSource> pSeen, BiomeSource pSource, ResourceKey<Level> pDimension, int pDepth) {
        if (pSource == null || pDepth > 3 || !pSeen.add(pSource)) {
            return;
        }
        pMap.put(pSource, pDimension);
        for (Class<?> type = pSource.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (!BiomeSource.class.isAssignableFrom(field.getType())) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    registerTree(pMap, pSeen, (BiomeSource) field.get(pSource), pDimension, pDepth + 1);
                } catch (ReflectiveOperationException | RuntimeException ignored) {
                }
            }
        }
    }

    private record NoiseFallback(RegistryAccess access, long seed, RandomState state) {
    }

    private record Compiled(ClimateParameter axis, DensityFunction function, float min, float max) {
        private boolean test(Climate.TargetPoint pPoint, DensityFunction.FunctionContext pContext) {
            double value = this.function == null ? this.axis.sample(pPoint) : this.function.compute(pContext);
            return BiomeCondition.within(this.min, this.max, value);
        }
    }

    private record CompiledDefinition(Holder.Reference<Biome> biome, List<Compiled> conditions) {
    }

    private static final class Snapshot {
        private final RegistryAccess access;
        private final Map<ResourceKey<Level>, List<CompiledDefinition>> definitions;
        private final Map<ResourceKey<Level>, Set<Holder<Biome>>> biomes;
        private final Map<BiomeSource, ResourceKey<Level>> dimensions = new IdentityHashMap<>();
        private final Map<BiomeSource, Extension> extensions = new IdentityHashMap<>();

        private Snapshot(RegistryAccess pAccess, Map<ResourceKey<Level>, List<CompiledDefinition>> pDefinitions, Map<ResourceKey<Level>, Set<Holder<Biome>>> pBiomes) {
            this.access = pAccess;
            this.definitions = pDefinitions;
            this.biomes = pBiomes;
        }

        private List<CompiledDefinition> definitionsOf(ResourceKey<Level> pDimension) {
            return pDimension == null ? null : this.definitions.get(pDimension);
        }

        private Set<Holder<Biome>> extend(BiomeSource pSource, Set<Holder<Biome>> pOriginal) {
            synchronized (LOCK) {
                Extension cached = this.extensions.get(pSource);
                if (cached != null && cached.original() == pOriginal) {
                    return cached.extended();
                }
            }
            ResourceKey<Level> dimension = dimensionOf(this, pSource);
            if (dimension == null) {
                return pOriginal;
            }
            Set<Holder<Biome>> biomeDefinitions = this.biomes.getOrDefault(dimension, Set.of());
            Set<Holder<Biome>> extended = pOriginal;
            if (!biomeDefinitions.isEmpty() && !pOriginal.containsAll(biomeDefinitions)) {
                Set<Holder<Biome>> union = new HashSet<>(pOriginal);
                union.addAll(biomeDefinitions);
                extended = Set.copyOf(union);
            }
            synchronized (LOCK) {
                this.extensions.put(pSource, new Extension(pOriginal, extended));
            }
            return extended;
        }

        private record Extension(Set<Holder<Biome>> original, Set<Holder<Biome>> extended) {
        }
    }
}

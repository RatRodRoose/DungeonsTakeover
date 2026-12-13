package com.ratrod.dungeonstakeover.common.worldgen.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.ratrod.dungeonstakeover.common.worldgen.feature.WeightedPlacedFeatureKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;
import java.util.function.Supplier;

public class RandomKeySelectorFeatureConfiguration implements FeatureConfiguration {
    public static final Codec<RandomKeySelectorFeatureConfiguration> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    WeightedPlacedFeatureKey.CODEC.listOf().fieldOf("features").forGetter(conf -> conf.features),
                    ResourceLocation.CODEC.xmap(resourceLocation -> (Supplier<ResourceKey<PlacedFeature>>)() -> ResourceKey.create(Registries.PLACED_FEATURE, resourceLocation), placedFeatureResourceKey -> placedFeatureResourceKey.get().location()).fieldOf("default").forGetter(conf -> conf.defaultFeature)
            ).apply(instance, RandomKeySelectorFeatureConfiguration::new)
    );
    public final List<WeightedPlacedFeatureKey> features;
    public final Supplier<ResourceKey<PlacedFeature>> defaultFeature;

    public RandomKeySelectorFeatureConfiguration(List<WeightedPlacedFeatureKey> $$0, Supplier<ResourceKey<PlacedFeature>> $$1) {
        this.features = $$0;
        this.defaultFeature = $$1;
    }
}

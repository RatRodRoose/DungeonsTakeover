package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.feature.NBTFeature;
import com.ratrod.dungeonstakeover.common.worldgen.feature.RandomKeySelectorFeature;
import com.ratrod.dungeonstakeover.common.worldgen.feature.SwampBoulderFeature;
import com.ratrod.dungeonstakeover.common.worldgen.feature.configuration.NBTFeatureConfiguration;
import com.ratrod.dungeonstakeover.common.worldgen.feature.configuration.RandomKeySelectorFeatureConfiguration;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTFeatures {
    public static final DeferredRegisterTyped<Feature<?>> FEATURE = DeferredRegisterTyped.create(Registries.FEATURE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<Feature<?>, SwampBoulderFeature> SWAMP_BOULDER = FEATURE.register("swamp_boulder", () -> new SwampBoulderFeature(NoneFeatureConfiguration.CODEC));
    public static final DeferredHolder<Feature<?>, Feature<NBTFeatureConfiguration>> NBT_FEATURE = FEATURE.register("nbt_feature", () -> new NBTFeature(NBTFeatureConfiguration.CODEC));
    public static final DeferredHolder<Feature<?>, Feature<RandomKeySelectorFeatureConfiguration>> RANDOM_KEY_SELECTOR = FEATURE.register("random_key_selector_feature", () -> new RandomKeySelectorFeature(RandomKeySelectorFeatureConfiguration.CODEC));

}
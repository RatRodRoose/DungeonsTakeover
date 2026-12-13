package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.biome.data.MainlandBiomeData;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class DTBiomes {
    public static final ResourceKey<Biome> SOGGY_SWAMP = registerBiomeKey("soggy_swamp");

    public static void bootstrap() {
        // NO-OP
    }

    public static void bootstrapBiomeData(BootstrapContext<Biome> ctx) {
        registerBiomeData(ctx, SOGGY_SWAMP, MainlandBiomeData.buildSoggySwamp(ctx));

    }

    private static ResourceKey<Biome> registerBiomeKey(String biomeName) {
        return registerBiomeKey(DungeonsTakeover.prefix(biomeName));
    }

    private static ResourceKey<Biome> registerBiomeKey(ResourceLocation biomeRL) {
        return ResourceKey.create(Registries.BIOME, biomeRL);
    }

    private static void registerBiomeData(BootstrapContext<Biome> ctx, ResourceKey<Biome> targetBiome, Biome builtBiome) {
        ctx.register(targetBiome, builtBiome);
    }
}
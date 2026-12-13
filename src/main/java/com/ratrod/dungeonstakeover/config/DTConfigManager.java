package com.ratrod.dungeonstakeover.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import org.apache.commons.lang3.tuple.Pair;

public class DTConfigManager {
    public static final ForgeConfigSpec CLIENT_SPEC;
    public static final DTClientConfig CLIENT;
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final DTCommonConfig COMMON;

    static {
        final Pair<DTClientConfig, ForgeConfigSpec> clientSpecPair = new ForgeConfigSpec.Builder().configure(DTClientConfig::new);

        CLIENT_SPEC = clientSpecPair.getRight();
        CLIENT = clientSpecPair.getLeft();

        final Pair<DTCommonConfig, ForgeConfigSpec> commonSpecPair = new ForgeConfigSpec.Builder().configure(DTCommonConfig::new);

        COMMON_SPEC = commonSpecPair.getRight();
        COMMON = commonSpecPair.getLeft();
    }

    public static void registerConfigs() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, CLIENT_SPEC, "dungeonstakeover-client.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_SPEC, "dungeonstakeover-common.toml");
    }
}

package com.ratrod.dungeonstakeover.config;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class DTConfigManager {
    public static final ModConfigSpec CLIENT_SPEC;
    public static final DTClientConfig CLIENT;
    public static final ModConfigSpec COMMON_SPEC;
    public static final DTCommonConfig COMMON;

    static {
        final Pair<DTClientConfig, ModConfigSpec> clientSpecPair = new ModConfigSpec.Builder().configure(DTClientConfig::new);

        CLIENT_SPEC = clientSpecPair.getRight();
        CLIENT = clientSpecPair.getLeft();

        final Pair<DTCommonConfig, ModConfigSpec> commonSpecPair = new ModConfigSpec.Builder().configure(DTCommonConfig::new);

        COMMON_SPEC = commonSpecPair.getRight();
        COMMON = commonSpecPair.getLeft();
    }

    public static void registerConfigs(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, CLIENT_SPEC, "dungeonstakeover-client.toml");
        modContainer.registerConfig(ModConfig.Type.STARTUP, COMMON_SPEC, "dungeonstakeover-common.toml");
    }
}

package com.ratrod.dungeonstakeover.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class DTClientConfig {
    public final ForgeConfigSpec.IntValue soulBarXOffset;
    public final ForgeConfigSpec.IntValue soulBarYOffset;
    public final ForgeConfigSpec.BooleanValue reducedParticles;

    public DTClientConfig(ForgeConfigSpec.Builder builder) {
        builder.push("GUI");
        builder.push("Soul Bar");

        soulBarXOffset = builder.comment("Soul bar horizontal offset").defineInRange("X Offset", 0, -1000, 1000);
        soulBarYOffset = builder.comment("Soul bar vertical offset").defineInRange("Y Offset", 0, -1000, 1000);

        builder.pop();
        builder.pop();

        builder.push("Particles");

        reducedParticles = builder.comment("Disables extra particle effects for better performance").define("Reduced Particles", false);

        builder.pop();
    }
}

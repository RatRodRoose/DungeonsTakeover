package com.ratrod.dungeonstakeover.client.misc;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTBiomes;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

public class SoggySwampMist {
    private static final RandomSource RANDOM = RandomSource.create();
    private static int timer = nextInterval();
    private static int spawned;

    private SoggySwampMist() {
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;

        if (player == null || minecraft.isPaused() || !isInBiome(player)) {
            timer = nextInterval();
            return;
        }

        if (--timer > 0) {
            return;
        }

        timer = nextInterval();
        spawn(player);
    }

    private static void spawn(LocalPlayer player) {
        RandomSource random = player.getRandom();
        double angle = random.nextDouble() * Math.PI * 2.0;
        float radius = Mth.lerp(random.nextFloat(), 24.0F, 32.0F);

        if (!DTConfigManager.CLIENT.reducedParticles.get()) {
            AAALevel.addParticle(player.level(), DTEffeks.SOGGY_SWAMP_FOG.named(DungeonsTakeover.prefix(DTEffeks.SOGGY_SWAMP_FOG.effek.getPath() + "/" + player.getId() + "/" + spawned++ % 12)).position(player.getX() + Math.cos(angle) * radius, player.getY() + Mth.lerp(random.nextFloat(), -1.0F, 2.0F), player.getZ() + Math.sin(angle) * radius).rotation(0.0F, random.nextFloat() * 360.0F, 0.0F).scale(Mth.lerp(random.nextFloat(), 7F, 10F)));
        }
    }

    private static boolean isInBiome(LocalPlayer player) {
        Level level = player.level();
        return level.dimension() == Level.OVERWORLD && BiomePresence.isIn(level, player.blockPosition(), DTBiomes.SOGGY_SWAMP);
    }

    private static int nextInterval() {
        return Mth.nextInt(RANDOM, 12, 24);
    }
}

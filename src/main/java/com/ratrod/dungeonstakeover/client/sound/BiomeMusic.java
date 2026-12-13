package com.ratrod.dungeonstakeover.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;

public class BiomeMusic {
    private static @Nullable BiomeMusicTheme currentTheme;
    private static @Nullable BiomeMusicSoundInstance current;

    private BiomeMusic() {
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;

        if (player == null) {
            discard();
            return;
        }

        BiomeMusicTheme theme = resolveTheme(player);

        if (BossMusic.isPlaying() || currentTheme != null && theme != currentTheme) {
            tickOutside(minecraft);
        } else if (theme != null) {
            tickInside(theme);
        } else {
            tickOutside(minecraft);
        }
    }

    private static void tickInside(BiomeMusicTheme theme) {
        if (currentTheme != theme) {
            stopCurrent();
            currentTheme = theme;
        }

        if (!isAudible(current)) {
            stopCurrent();
            current = play(theme);
            current.fadeIn();
            return;
        }

        current.fadeIn();
    }

    private static void tickOutside(Minecraft minecraft) {
        if (current == null || !isAudible(current)) {
            current = null;
            currentTheme = null;
            return;
        }

        current.fadeOut();

        if (current.isFadeComplete()) {
            minecraft.getSoundManager().stop(current);

            if (BossMusic.isPlaying()) {
                current = null;
                currentTheme = null;
            }
        }
    }

    private static BiomeMusicSoundInstance play(BiomeMusicTheme theme) {
        BiomeMusicSoundInstance instance = new BiomeMusicSoundInstance(theme.sound().value());
        Minecraft.getInstance().getSoundManager().play(instance);
        return instance;
    }

    private static @Nullable BiomeMusicTheme resolveTheme(LocalPlayer player) {
        return BiomeMusicTheme.find(player.level(), player.blockPosition());
    }

    private static boolean isAudible(@Nullable BiomeMusicSoundInstance instance) {
        return instance != null
                && !instance.isStopped()
                && Minecraft.getInstance().getSoundManager().isActive(instance);
    }

    public static boolean isActive() {
        if (currentTheme != null) {
            return true;
        }

        LocalPlayer player = Minecraft.getInstance().player;
        return player != null && resolveTheme(player) != null;
    }

    private static void stopCurrent() {
        if (current != null) {
            Minecraft.getInstance().getSoundManager().stop(current);
        }

        current = null;
    }

    private static void discard() {
        stopCurrent();
        currentTheme = null;
    }
}

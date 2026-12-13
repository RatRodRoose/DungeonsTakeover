package com.ratrod.dungeonstakeover.client.sound;

import com.ratrod.dungeonstakeover.common.entities.BossMusicTheme;
import com.ratrod.dungeonstakeover.common.entities.DTBossMusic;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class BossMusic {
    private static final Map<Integer, BossMusicState> ACTIVE = new Int2ObjectArrayMap<>();
    private static @Nullable BossMusicSoundInstance ending;

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;

        if (minecraft.level == null || player == null) {
            ACTIVE.clear();
            ending = null;
            return;
        }

        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (entity instanceof DTBossMusic bossMusic) {
                tickBoss(bossMusic, entity, player);
            }
        }

        ACTIVE.entrySet().removeIf(entry -> {
            if (minecraft.level.getEntity(entry.getKey()) != null) {
                return false;
            }

            entry.getValue().discard();
            return true;
        });

        if (ending != null && !holdsSound(ending)) {
            ending = null;
        }
    }

    public static boolean isPlaying() {
        if (ending != null && !ending.isSilent()) {
            return true;
        }

        for (BossMusicState state : ACTIVE.values()) {
            if (state.instance != null && !state.instance.isSilent()) {
                return true;
            }
        }

        return false;
    }

    private static void tickBoss(DTBossMusic bossMusic, Entity entity, Player player) {
        BossMusicTheme theme = bossMusic.musicTheme();
        int entityId = entity.getId();
        BossMusicState state = ACTIVE.get(entityId);

        if (entity instanceof LivingEntity living && living.isDeadOrDying()) {
            playEnd(entityId, theme);
            return;
        }

        if (!bossMusic.isAggroed() || entity.distanceToSqr(player) > 48.0 * 48.0) {
            if (state != null) {
                state.active = false;
                state.fadeOut();
            }

            return;
        }

        if (state == null) {
            state = new BossMusicState();
            ACTIVE.put(entityId, state);
        }

        if (!state.active) {
            state.active = true;

            if (holdsSound(state.instance)) {
                state.instance.cancelFade();
            } else {
                state.discard();
                state.instance = playTheme(theme);
            }

            return;
        }

        if (state.instance == null) {
            state.instance = playTheme(theme);

            return;
        }

        if (state.instance.isFinished()) {
            state.discard();
            state.instance = playLoop(theme);

            return;
        }

        if (!holdsSound(state.instance)) {
            state.discard();
            state.instance = playTheme(theme);

            return;
        }
    }

    private static boolean holdsSound(@Nullable BossMusicSoundInstance instance) {
        return instance != null
                && !instance.isStopped()
                && !instance.isFinished()
                && !instance.isSilent()
                && Minecraft.getInstance().getSoundManager().isActive(instance);
    }

    private static @Nullable BossMusicSoundInstance playTheme(BossMusicTheme theme) {
        if (theme.start() != null) {
            return play(theme.start().value(), false, theme.startTicks());
        }

        if (theme.loop() != null) {
            return play(theme.loop().value(), true, 0);
        }

        return null;
    }

    private static @Nullable BossMusicSoundInstance playLoop(BossMusicTheme theme) {
        return theme.loop() != null ? play(theme.loop().value(), true, 0) : null;
    }

    private static void playEnd(int entityId, BossMusicTheme theme) {
        BossMusicState state = ACTIVE.remove(entityId);

        if (state == null) {
            return;
        }

        state.discard();

        if (theme.end() != null) {
            ending = play(theme.end().value(), false, 0);
        }
    }

    private static BossMusicSoundInstance play(SoundEvent sound, boolean looping, int length) {
        BossMusicSoundInstance instance = new BossMusicSoundInstance(sound, looping, length);
        Minecraft.getInstance().getSoundManager().play(instance);
        return instance;
    }

    private static final class BossMusicState {
        private BossMusicSoundInstance instance;
        private boolean active;

        private void fadeOut() {
            if (this.instance != null) {
                this.instance.fadeOut();
            }
        }

        private void discard() {
            BossMusicSoundInstance current = this.instance;

            if (current != null && !current.isStopped()) {
                Minecraft.getInstance().getSoundManager().stop(current);
            }

            this.instance = null;
        }
    }
}

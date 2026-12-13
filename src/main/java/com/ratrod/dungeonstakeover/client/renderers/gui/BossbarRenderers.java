package com.ratrod.dungeonstakeover.client.renderers.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.misc.ClientBossBarData;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BossbarRenderers {
    protected static final ResourceLocation BARS_LOCATION = DungeonsTakeover.prefix("textures/gui/corrupted_cauldron_bar.png");

    private static final Map<UUID, DamageTrail> DAMAGE_TRAILS = new HashMap<>();

    public static void renderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        int bossIdx = ClientBossBarData.getBossIdx(event.getBossEvent().getId());

        if (bossIdx == 0) {
            renderCorruptedCauldronBar(event);
        }
    }

    private static void renderCorruptedCauldronBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        GuiGraphics guiGraphics = event.getGuiGraphics();
        Minecraft mc = Minecraft.getInstance();
        int x = event.getX();
        int y = event.getY() + 15;
        Component name = event.getBossEvent().getName();

        float progress = event.getBossEvent().getProgress();
        float trail = updateDamageTrail(event.getBossEvent().getId(), progress);

        RenderSystem.enableBlend();

        // Empty bar
        guiGraphics.blit(BARS_LOCATION, x, y, 19, 10, 182, 5, 216, 80);

        // Damage Stack
        if (trail > progress + 1.0E-4F) {
            int trailWidth = Mth.clamp((int) (182 * trail), 0, 182);

            if (trailWidth > 0) {
                guiGraphics.blit(BARS_LOCATION, x, y, 19, 47, trailWidth, 5, 216, 80);
            }
        }

        int filledWidth = Mth.clamp((int) (182 * progress), 0, 182);

        // Filled bar
        if (filledWidth > 0) {
            guiGraphics.blit(BARS_LOCATION, x, y, 19, 2, filledWidth, 5, 216, 80);
        }

        // Overlay
        guiGraphics.blit(BARS_LOCATION, x - 3, y - 9, 16, 17, 187, 18, 216, 80);

        int textWidth = mc.font.width(name);
        int textX = x + (182 - textWidth) / 2;
        int textY = event.getY() + 2;

        guiGraphics.drawString(mc.font, name, textX, textY, 0xFFFFFF, true);

        RenderSystem.disableBlend();

        event.setCanceled(true);
    }

    private static float updateDamageTrail(UUID bossBarId, float progress) {
        long now = Util.getMillis();

        DamageTrail trail = DAMAGE_TRAILS.computeIfAbsent(bossBarId, key -> {
            DamageTrail created = new DamageTrail();
            created.trail = progress;
            created.previous = progress;
            created.lastDamageMs = now;
            created.lastFrameMs = now;
            created.lastSeenMs = now;
            return created;
        });

        long dt = now - trail.lastFrameMs;
        trail.lastFrameMs = now;
        trail.lastSeenMs = now;

        if (progress < trail.previous - 1.0E-4F) {
            trail.trail = Math.max(trail.trail, trail.previous);
            trail.lastDamageMs = now;
        }

        trail.trail = Math.max(trail.trail, progress);

        if (now - trail.lastDamageMs > 1750L) {
            trail.trail = Math.max(progress, trail.trail - (dt / 1000.0F) * 0.5F);
        }

        trail.previous = progress;
        pruneTrails(now);

        return trail.trail;
    }

    private static void pruneTrails(long now) {
        DAMAGE_TRAILS.entrySet().removeIf(entry -> now - entry.getValue().lastSeenMs > 30000L);
    }

    private static final class DamageTrail {
        private float trail;
        private float previous;
        private long lastDamageMs;
        private long lastFrameMs;
        private long lastSeenMs;
    }
}

package com.ratrod.dungeonstakeover.client.renderers.gui;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.player.SoulData;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.util.SoulUtil;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

public class SoulBarRenderer {
    protected static final ResourceLocation SOUL_BAR_EMPTY = DungeonsTakeover.prefix("textures/gui/soul_bar_empty.png");
    protected static final ResourceLocation SOUL_BAR_FULL = DungeonsTakeover.prefix("textures/gui/soul_bar_full.png");
    protected static final ResourceLocation SOUL_BAR_CHARGE = DungeonsTakeover.prefix("textures/gui/soul_bar_charge.png");

    private static float chargeTrail = -1.0F;
    private static float previousProgress = -1.0F;
    private static long lastChangeMs;
    private static long lastFrameMs;

    public static void render(GuiGraphics pGuiGraphics) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        if (player == null || mc.gameMode == null || mc.options.hideGui || mc.gameMode.getPlayerMode() == GameType.SPECTATOR) {
            return;
        }

        if (SoulUtil.getSoulGathering(player) <= 0) {
            return;
        }

        int scaledHeight = Mth.ceil(33 * 0.8F);
        int x = pGuiGraphics.guiWidth() / 2 + 182 / 2 + 4 + DTConfigManager.CLIENT.soulBarXOffset.get();
        int y = pGuiGraphics.guiHeight() - 22 + (22 - scaledHeight) / 2 - 4 + DTConfigManager.CLIENT.soulBarYOffset.get();

        SoulData data = SoulUtil.getSoulData(player);
        float progress = data.getProgress();
        float trail = updateChargeTrail(progress);

        pGuiGraphics.pose().pushPose();
        pGuiGraphics.pose().translate(x, y, 0.0F);
        pGuiGraphics.pose().scale(0.8F, 0.8F, 1.0F);

        pGuiGraphics.blit(SOUL_BAR_EMPTY, 0, 0, 0, 0, 29, 33, 29, 33);

        int trailHeight = Mth.clamp(Mth.ceil(33 * trail), 0, 33);

        if (trailHeight > 0) {
            pGuiGraphics.blit(SOUL_BAR_CHARGE, 0, 33 - trailHeight, 0, 33 - trailHeight, 29, trailHeight, 29, 33);
        }

        int filledHeight = Mth.clamp(Mth.ceil(33 * progress), 0, 33);

        if (filledHeight > 0) {
            pGuiGraphics.blit(SOUL_BAR_FULL, 0, 33 - filledHeight, 0, 33 - filledHeight, 29, filledHeight, 29, 33);
        }

        pGuiGraphics.pose().popPose();
    }

    private static float updateChargeTrail(float pProgress) {
        long now = Util.getMillis();

        if (chargeTrail < 0.0F) {
            chargeTrail = pProgress;
            previousProgress = pProgress;
            lastChangeMs = now;
            lastFrameMs = now;
            return chargeTrail;
        }

        long dt = now - lastFrameMs;
        lastFrameMs = now;

        if (Math.abs(pProgress - previousProgress) > 1.0E-4F) {
            chargeTrail = Math.max(chargeTrail, previousProgress);

            if (pProgress > chargeTrail) {
                chargeTrail = pProgress;
            }

            lastChangeMs = now;
        }

        chargeTrail = Math.max(chargeTrail, pProgress);

        if (now - lastChangeMs > 1750L) {
            chargeTrail = Math.max(pProgress, chargeTrail - (dt / 1000.0F) * 0.5F);
        }

        previousProgress = pProgress;

        return chargeTrail;
    }
}

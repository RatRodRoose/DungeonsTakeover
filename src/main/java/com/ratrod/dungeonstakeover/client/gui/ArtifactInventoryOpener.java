package com.ratrod.dungeonstakeover.client.gui;

import com.ratrod.dungeonstakeover.common.inventory.ArtifactSlot;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

public class ArtifactInventoryOpener {
    public static void openInCreative() {
        ArtifactSlot.setExpanded(true);
        Minecraft mc = Minecraft.getInstance();

        if (mc.player != null) {
            mc.setScreen(new InventoryScreen(mc.player));
        }
    }

    public static void toggle() {
        ArtifactSlot.setExpanded(!ArtifactSlot.isExpanded());
        Minecraft mc = Minecraft.getInstance();

        if (!ArtifactSlot.isExpanded() && mc.player != null && mc.gameMode != null && mc.gameMode.hasInfiniteItems()) {
            mc.setScreen(new CreativeModeInventoryScreen(mc.player, mc.player.connection.enabledFeatures(), mc.options.operatorItemsTab().get()));
        }
    }
}

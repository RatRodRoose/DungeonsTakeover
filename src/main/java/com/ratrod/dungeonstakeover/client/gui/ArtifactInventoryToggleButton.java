package com.ratrod.dungeonstakeover.client.gui;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.inventory.ArtifactSlot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ArtifactInventoryToggleButton extends AbstractButton {
    private static final ResourceLocation ICON = DungeonsTakeover.prefix("textures/gui/artifacts_button.png");
    private static final ResourceLocation HIGHLIGHT = DungeonsTakeover.prefix("textures/gui/artifacts_button_highlight.png");

    private final Runnable onPress;
    private boolean abovePlayerModel;

    public ArtifactInventoryToggleButton(int pX, int pY, Runnable pOnPress) {
        super(pX, pY, 15, 15, Component.translatable("gui.dungeonstakeover.artifact_slots.toggle"));
        this.onPress = pOnPress;
        this.setTooltip(Tooltip.create(this.getMessage()));
    }

    public void setAbovePlayerModel(boolean pAbovePlayerModel) {
        this.abovePlayerModel = pAbovePlayerModel;
    }

    @Override
    public void onPress() {
        this.onPress.run();
    }

    @Override
    protected void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        ResourceLocation texture = this.isHoveredOrFocused() || ArtifactSlot.isExpanded() ? HIGHLIGHT : ICON;
        int blitOffset = this.abovePlayerModel ? 51 : 0;

        pGuiGraphics.blit(texture, this.getX(), this.getY(), blitOffset, 0.0F, 0.0F, 15, 15, 15, 15);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {
        pNarrationElementOutput.add(NarratedElementType.TITLE, this.getMessage());
    }
}

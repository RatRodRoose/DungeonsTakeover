package com.ratrod.dungeonstakeover.mixin;

import com.ratrod.dungeonstakeover.client.gui.ArtifactInventoryOpener;
import com.ratrod.dungeonstakeover.client.gui.ArtifactInventoryToggleButton;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeModeInventoryScreenMixin {
    @Unique
    private ArtifactInventoryToggleButton dungeonstakeover$artifactButton;

    @Inject(method = "init", at = @At("TAIL"))
    private void dungeonstakeover$addArtifactButton(CallbackInfo pCallbackInfo) {
        this.dungeonstakeover$artifactButton = new ArtifactInventoryToggleButton(0, 0, ArtifactInventoryOpener::openInCreative);
        ((ScreenInvoker) this).dungeonstakeover$addRenderableWidget(this.dungeonstakeover$artifactButton);
        this.dungeonstakeover$updateArtifactButton();
    }

    @Inject(method = "containerTick", at = @At("TAIL"))
    private void dungeonstakeover$tickArtifactButton(CallbackInfo pCallbackInfo) {
        this.dungeonstakeover$updateArtifactButton();
    }

    @Inject(method = "renderBg", at = @At("TAIL"))
    private void dungeonstakeover$renderArtifactButton(GuiGraphics pGuiGraphics, float pPartialTick, int pMouseX, int pMouseY, CallbackInfo pCallbackInfo) {
        this.dungeonstakeover$updateArtifactButton();
    }

    @Unique
    private void dungeonstakeover$updateArtifactButton() {
        ArtifactInventoryToggleButton button = this.dungeonstakeover$artifactButton;

        if (button == null) {
            return;
        }

        CreativeModeInventoryScreen screen = (CreativeModeInventoryScreen) (Object) this;
        boolean inventoryOpen = screen.isInventoryOpen() && screen.getMenu().slots.size() > 6;

        button.visible = inventoryOpen;

        if (!inventoryOpen) {
            return;
        }

        Slot chestplate = screen.getMenu().slots.get(6);
        button.setPosition(screen.getGuiLeft() + chestplate.x + 18, screen.getGuiTop() + chestplate.y);
    }
}

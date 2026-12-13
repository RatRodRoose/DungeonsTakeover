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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeModeInventoryScreenMixin {
    @Unique
    private ArtifactInventoryToggleButton dungeonstakeover$artifactButton;

    @Unique
    private boolean dungeonstakeover$artifactButtonPressed;

    @Inject(method = "init", at = @At("TAIL"))
    private void dungeonstakeover$addArtifactButton(CallbackInfo pCallbackInfo) {
        this.dungeonstakeover$artifactButtonPressed = false;
        this.dungeonstakeover$artifactButton = new ArtifactInventoryToggleButton(0, 0, ArtifactInventoryOpener::openInCreative);
        this.dungeonstakeover$updateArtifactButton();
    }

    @Inject(method = "containerTick", at = @At("TAIL"))
    private void dungeonstakeover$tickArtifactButton(CallbackInfo pCallbackInfo) {
        this.dungeonstakeover$updateArtifactButton();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void dungeonstakeover$drawArtifactButton(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick, CallbackInfo pCallbackInfo) {
        ArtifactInventoryToggleButton button = this.dungeonstakeover$artifactButton;

        if (button == null || !button.visible) {
            return;
        }

        button.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void dungeonstakeover$artifactButtonClicked(double pMouseX, double pMouseY, int pButton, CallbackInfoReturnable<Boolean> pCallbackInfo) {
        ArtifactInventoryToggleButton button = this.dungeonstakeover$artifactButton;

        if (button == null || !button.visible) {
            return;
        }

        if (button.mouseClicked(pMouseX, pMouseY, pButton)) {
            this.dungeonstakeover$artifactButtonPressed = true;
            pCallbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"), cancellable = true)
    private void dungeonstakeover$artifactButtonReleased(double pMouseX, double pMouseY, int pButton, CallbackInfoReturnable<Boolean> pCallbackInfo) {
        if (!this.dungeonstakeover$artifactButtonPressed) {
            return;
        }

        this.dungeonstakeover$artifactButtonPressed = false;
        ArtifactInventoryToggleButton button = this.dungeonstakeover$artifactButton;

        if (button == null || !button.visible) {
            return;
        }

        if (button.mouseReleased(pMouseX, pMouseY, pButton)) {
            pCallbackInfo.setReturnValue(true);
        }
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

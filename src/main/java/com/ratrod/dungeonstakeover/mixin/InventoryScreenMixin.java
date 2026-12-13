package com.ratrod.dungeonstakeover.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.ratrod.dungeonstakeover.client.gui.ArtifactInventoryOpener;
import com.ratrod.dungeonstakeover.client.gui.ArtifactInventoryToggleButton;
import com.ratrod.dungeonstakeover.common.inventory.ArtifactSlot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashSet;
import java.util.Set;

@Mixin(InventoryScreen.class)
public class InventoryScreenMixin {
    @Unique
    private ArtifactInventoryToggleButton dungeonstakeover$artifactButton;

    @Unique
    private final Set<AbstractWidget> dungeonstakeover$hiddenWidgets = new HashSet<>();

    @Unique
    private boolean dungeonstakeover$artifactButtonPressed;

    @ModifyExpressionValue(method = {"init", "containerTick"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;hasInfiniteItems()Z"))
    private boolean dungeonstakeover$keepSurvivalScreenInCreative(boolean pOriginal) {
        return pOriginal && !ArtifactSlot.isExpanded();
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void dungeonstakeover$addArtifactButton(CallbackInfo pCallbackInfo) {
        this.dungeonstakeover$hiddenWidgets.clear();
        this.dungeonstakeover$artifactButtonPressed = false;
        this.dungeonstakeover$artifactButton = new ArtifactInventoryToggleButton(0, 0, ArtifactInventoryOpener::toggle);
        this.dungeonstakeover$artifactButton.setAbovePlayerModel(true);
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
    private void dungeonstakeover$renderArtifactSlots(GuiGraphics pGuiGraphics, float pPartialTick, int pMouseX, int pMouseY, CallbackInfo pCallbackInfo) {
        InventoryScreen screen = (InventoryScreen) (Object) this;
        int leftPos = screen.getGuiLeft();
        int topPos = screen.getGuiTop();

        if (this.dungeonstakeover$artifactButton != null) {
            this.dungeonstakeover$artifactButton.setPosition(leftPos + 26, topPos + 62);
        }

        this.dungeonstakeover$updateOtherWidgets();

        if (!ArtifactSlot.isExpanded()) {
            return;
        }

        ResourceLocation texture = new ResourceLocation("textures/gui/container/inventory.png");

        for (int i = 0; i < 3; i++) {
            pGuiGraphics.blit(texture, leftPos + 97 + i * 18, topPos + 61, 7.0F, 83.0F, 18, 18, 256, 256);
        }
    }

    @Unique
    private void dungeonstakeover$updateOtherWidgets() {
        InventoryScreen screen = (InventoryScreen) (Object) this;

        if (ArtifactSlot.isExpanded()) {
            for (GuiEventListener listener : screen.children()) {
                if (listener instanceof AbstractWidget widget && widget != this.dungeonstakeover$artifactButton && widget.visible) {
                    widget.visible = false;
                    this.dungeonstakeover$hiddenWidgets.add(widget);
                }
            }

            return;
        }

        for (AbstractWidget widget : this.dungeonstakeover$hiddenWidgets) {
            widget.visible = true;
        }

        this.dungeonstakeover$hiddenWidgets.clear();
    }
}

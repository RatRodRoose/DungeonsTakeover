package com.ratrod.dungeonstakeover.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.ratrod.dungeonstakeover.registry.DTKeybinds;
import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.common.player.ArtifactData;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.network.c2s.CastArtifactPacket;
import com.ratrod.dungeonstakeover.util.ArtifactUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public class ArtifactWheelScreen extends Screen {

    private int tickCount;
    private int selectedIndex = -1;

    public ArtifactWheelScreen() {
        super(Component.translatable("screen.dungeonstakeover.artifacts"));
    }

    public static boolean hasArtifacts(Player pPlayer) {
        if (pPlayer == null) {
            return false;
        }

        ArtifactData data = ArtifactUtil.getArtifactData(pPlayer);

        for (int i = 0; i < 3; i++) {
            if (!data.getItem(i).isEmpty()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        this.tickCount++;
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        Player player = this.minecraft.player;

        if (player == null) {
            return;
        }

        ArtifactData data = ArtifactUtil.getArtifactData(player);

        int centerX = pGuiGraphics.guiWidth() / 2;
        int centerY = pGuiGraphics.guiHeight() / 2;

        float radiusScale = easeOutQuart(Mth.clamp((this.tickCount + pPartialTick) / 5.0F, 0.0F, 1.0F));
        float sliceAngle = (float) (Math.PI * 2.0 / 3);

        this.selectedIndex = this.getHoveredIndex(pMouseX - centerX, pMouseY - centerY, radiusScale);

        pGuiGraphics.pose().pushPose();
        pGuiGraphics.pose().translate(centerX, centerY, 0.0F);

        for (int i = 0; i < 3; i++) {
            float centerAngle = i * sliceAngle - (float) (Math.PI / 2.0);
            ItemStack stack = data.getItem(i);
            int color = 0x32000000;

            if (stack.isEmpty()) {
                color = 0x22000000;
            } else if (!canCast(player, stack)) {
                color = 0x50800000;
            } else if (i == this.selectedIndex) {
                color = 0x40FFFFFF;
            }

            this.drawSlice(pGuiGraphics.pose(), 24.0F * radiusScale, 80.0F * radiusScale, centerAngle - sliceAngle / 2.0F, centerAngle + sliceAngle / 2.0F, color);
        }

        pGuiGraphics.pose().popPose();

        for (int i = 0; i < 3; i++) {
            ItemStack stack = data.getItem(i);

            if (stack.isEmpty()) {
                continue;
            }

            float angle = i * sliceAngle - (float) (Math.PI / 2.0);
            int iconX = (int) (centerX + Mth.cos(angle) * 58.0F * radiusScale) - 32 / 2;
            int iconY = (int) (centerY + Mth.sin(angle) * 58.0F * radiusScale) - 32 / 2;

            pGuiGraphics.pose().pushPose();
            pGuiGraphics.pose().translate(iconX, iconY, 0.0F);
            pGuiGraphics.pose().scale((float) 32 / 16.0F, (float) 32 / 16.0F, 1.0F);
            pGuiGraphics.renderItem(stack, 0, 0);
            pGuiGraphics.pose().popPose();
        }

        this.renderSelectionText(pGuiGraphics, player, data, centerX, centerY);
    }

    protected void renderSelectionText(GuiGraphics pGuiGraphics, Player pPlayer, ArtifactData pData, int pCenterX, int pCenterY) {
        if (this.selectedIndex < 0) {
            return;
        }

        ItemStack stack = pData.getItem(this.selectedIndex);

        if (!(stack.getItem() instanceof ArtifactItem artifact)) {
            return;
        }

        pGuiGraphics.drawCenteredString(this.font, stack.getHoverName(), pCenterX, pCenterY - 30, 0xFFFFFFFF);
        pGuiGraphics.drawCenteredString(this.font, Component.translatable("tooltip.dungeonstakeover.artifact.soul_cost", artifact.getSoulCost()), pCenterX, pCenterY + 12, canCast(pPlayer, stack) ? 0xFF5EB9F2 : 0xFFFF5555);

        if (isOnCooldown(pPlayer, stack)) {
            int remaining = Mth.ceil(pPlayer.getCooldowns().getCooldownPercent(stack.getItem(), 0.0F) * artifact.getCooldownTicks() / 20.0F);
            pGuiGraphics.drawCenteredString(this.font, Component.translatable("tooltip.dungeonstakeover.artifact.cooldown", remaining), pCenterX, pCenterY + 22, 0xFFFF5555);
        }
    }

    protected int getHoveredIndex(double pDeltaX, double pDeltaY, float pRadiusScale) {
        double distance = Math.sqrt(pDeltaX * pDeltaX + pDeltaY * pDeltaY);

        if (distance < 24.0F * pRadiusScale || distance > 80.0F * pRadiusScale) {
            return -1;
        }

        double mouseAngle = Math.atan2(pDeltaY, pDeltaX);
        float normalizedAngle = Mth.positiveModulo((float) (mouseAngle / (Math.PI * 2.0) + 0.25 + 0.5 / 3), 1.0F);
        return (int) (normalizedAngle * 3) % 3;
    }

    protected void drawSlice(PoseStack pPoseStack, float pInnerRadius, float pOuterRadius, float pStartAngle, float pEndAngle, int pColor) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);

        BufferBuilder buffer = Tesselator.getInstance().getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        Matrix4f pose = pPoseStack.last().pose();

        int alpha = pColor >>> 24 & 0xFF;
        int red = pColor >> 16 & 0xFF;
        int green = pColor >> 8 & 0xFF;
        int blue = pColor & 0xFF;

        float gap = 2.0F;
        float innerOffset = (float) Math.asin(Mth.clamp(gap / pInnerRadius, -1.0F, 1.0F));
        float outerOffset = (float) Math.asin(Mth.clamp(gap / pOuterRadius, -1.0F, 1.0F));

        for (int i = 0; i < 24; i++) {
            float progress1 = (float) i / 24;
            float progress2 = (float) (i + 1) / 24;

            float angle1 = Mth.lerp(progress1, pStartAngle, pEndAngle);
            float angle2 = Mth.lerp(progress2, pStartAngle, pEndAngle);

            float inner1 = angle1 + Mth.lerp(progress1, innerOffset, -innerOffset);
            float outer1 = angle1 + Mth.lerp(progress1, outerOffset, -outerOffset);
            float inner2 = angle2 + Mth.lerp(progress2, innerOffset, -innerOffset);
            float outer2 = angle2 + Mth.lerp(progress2, outerOffset, -outerOffset);

            buffer.vertex(pose, Mth.cos(inner1) * pInnerRadius, Mth.sin(inner1) * pInnerRadius, 0.0F).color(red, green, blue, alpha).endVertex();
            buffer.vertex(pose, Mth.cos(inner2) * pInnerRadius, Mth.sin(inner2) * pInnerRadius, 0.0F).color(red, green, blue, alpha).endVertex();
            buffer.vertex(pose, Mth.cos(outer2) * pOuterRadius, Mth.sin(outer2) * pOuterRadius, 0.0F).color(red, green, blue, alpha).endVertex();
            buffer.vertex(pose, Mth.cos(outer1) * pOuterRadius, Mth.sin(outer1) * pOuterRadius, 0.0F).color(red, green, blue, alpha).endVertex();
        }

        BufferUploader.drawWithShader(buffer.end());
        RenderSystem.disableBlend();
    }

    @Override
    public boolean keyReleased(int pKeyCode, int pScanCode, int pModifiers) {
        if (DTKeybinds.ARTIFACT_MENU.matches(pKeyCode, pScanCode)) {
            this.castSelected();
            this.onClose();
            return true;
        }

        return super.keyReleased(pKeyCode, pScanCode, pModifiers);
    }

    @Override
    public void removed() {
        super.removed();
        DTKeybinds.ARTIFACT_MENU.consumeClick();
    }

    protected void castSelected() {
        Player player = this.minecraft.player;

        if (player == null || this.selectedIndex < 0) {
            return;
        }

        ItemStack stack = ArtifactUtil.getArtifactData(player).getItem(this.selectedIndex);

        if (stack.getItem() instanceof ArtifactItem artifact && artifact.canActivate(player)) {
            artifact.cast(player.level(), player, stack);
            DTNetwork.sendToServer(new CastArtifactPacket(this.selectedIndex));
        }
    }

    protected static boolean canCast(Player pPlayer, ItemStack pStack) {
        return pStack.getItem() instanceof ArtifactItem artifact && artifact.canActivate(pPlayer);
    }

    protected static boolean isOnCooldown(Player pPlayer, ItemStack pStack) {
        return pPlayer.getCooldowns().isOnCooldown(pStack.getItem());
    }

    protected static float easeOutQuart(float pProgress) {
        float inverse = 1.0F - pProgress;
        return 1.0F - inverse * inverse * inverse * inverse;
    }
}

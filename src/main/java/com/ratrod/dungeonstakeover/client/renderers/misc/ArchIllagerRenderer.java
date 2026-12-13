package com.ratrod.dungeonstakeover.client.renderers.misc;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.models.entity.misc.ArchIllagerModel;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.common.entities.misc.ArchIllagerApparition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class ArchIllagerRenderer extends EntityRenderer<ArchIllagerApparition> {
    public static final ResourceLocation TEXTURE = DungeonsTakeover.prefix("textures/entity/boss/arch_illager.png");
    public static final ResourceLocation GLOW_TEXTURE = DungeonsTakeover.prefix("textures/entity/boss/arch_illager_glow.png");
    public static final ResourceLocation GLOW_TEXTURE_2 = DungeonsTakeover.prefix("textures/entity/boss/arch_illager_glow_2.png");

    private final ArchIllagerModel model;

    public ArchIllagerRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);

        this.model = new ArchIllagerModel(pContext.bakeLayer(DTModelLayers.ARCH_ILLAGER));
    }

    public ArchIllagerModel getModel() {
        return this.model;
    }

    @Override
    public void render(ArchIllagerApparition pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        pPoseStack.pushPose();
        pPoseStack.mulPose(Axis.YP.rotationDegrees(180.0F - pEntityYaw));
        pPoseStack.scale(-1.0F, -1.0F, 1.0F);
        pPoseStack.translate(0.0F, -1.5F, 0.0F);

        this.model.setupAnim(pEntity, 0.0F, 0.0F, (float) pEntity.tickCount + pPartialTick, 0.0F, 0.0F);

        VertexConsumer vertexConsumer = pBuffer.getBuffer(this.model.renderType(TEXTURE));
        this.model.renderToBuffer(pPoseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY, -1);

        this.renderGlow(pEntity, pPartialTick, pPoseStack, pBuffer, pPackedLight);

        pPoseStack.popPose();

        super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);
    }

    private void renderGlow(ArchIllagerApparition pEntity, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        float glow = Mth.clamp((pEntity.tickCount + pPartialTick - 45.0F) / 10.0F, 0.0F, 1.0F);

        if (glow < 1.0F) {
            this.model.renderToBuffer(pPoseStack, pBuffer.getBuffer(RenderType.entityTranslucentEmissive(GLOW_TEXTURE, false)), pPackedLight, OverlayTexture.NO_OVERLAY, Mth.clamp((int) ((1.0F - glow) * 255.0F), 0, 255) << 24 | 0xFFFFFF);
        }

        if (glow > 0.0F) {
            this.model.renderToBuffer(pPoseStack, pBuffer.getBuffer(RenderType.entityTranslucentEmissive(GLOW_TEXTURE_2, false)), pPackedLight, OverlayTexture.NO_OVERLAY, Mth.clamp((int) (glow * 255.0F), 0, 255) << 24 | 0xFFFFFF);
        }
    }

    @Override
    public ResourceLocation getTextureLocation(ArchIllagerApparition pEntity) {
        return TEXTURE;
    }
}

package com.ratrod.dungeonstakeover.client.renderers.misc;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.ratrod.dungeonstakeover.client.models.misc.FireEntityModel;
import com.ratrod.dungeonstakeover.client.renderers.base.DTRenderType;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.client.textures.AnimatedTextures;
import com.ratrod.dungeonstakeover.common.entities.misc.ConjuredFire;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;

public class ConjuredFireRenderer extends EntityRenderer<ConjuredFire> {
    private final FireEntityModel<ConjuredFire> model;

    public ConjuredFireRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);

        this.model = new FireEntityModel<>(pContext.bakeLayer(DTModelLayers.CONJURED_FIRE));
    }

    @Override
    public void render(ConjuredFire pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        pPoseStack.pushPose();
        pPoseStack.mulPose(Axis.YP.rotationDegrees(90.0F - pEntity.getYRot()));
        pPoseStack.scale(-1.0F, -1.0F, 1.0F);
        pPoseStack.translate(0.0F, -1.45F, 0.0F);

        this.model.setupAnim(pEntity, 0.0F, 0.0F, (float) pEntity.tickCount + pPartialTick, 0.0F, 0.0F);

        VertexConsumer vertexConsumer = pBuffer.getBuffer(this.model.renderType(this.getTextureLocation(pEntity)));
        this.model.renderToBuffer(pPoseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY, FastColor.ARGB32.colorFromFloat(0.15F, 1.0F, 1.0F, 1.0F));

        VertexConsumer fire = pBuffer.getBuffer(DTRenderType.glow(this.getTextureLocation(pEntity)));
        this.model.renderToBuffer(pPoseStack, fire, LightTexture.pack(15, 0), OverlayTexture.NO_OVERLAY, -1);

        VertexConsumer glow = pBuffer.getBuffer(DTRenderType.glow(this.getTextureLocation(pEntity)));
        this.model.renderToBuffer(pPoseStack, glow, LightTexture.pack(15, 0), OverlayTexture.NO_OVERLAY, -1);

        pPoseStack.popPose();

        super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);
    }

    @Override
    protected int getBlockLightLevel(ConjuredFire pEntity, BlockPos pPos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(ConjuredFire pEntity) {
        ResourceLocation location = pEntity.getResourceLocation();
        AnimatedTextures.register(location);

        return location;
    }
}

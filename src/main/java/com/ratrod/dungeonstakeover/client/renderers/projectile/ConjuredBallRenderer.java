package com.ratrod.dungeonstakeover.client.renderers.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.models.projectile.ConjuredBallModel;
import com.ratrod.dungeonstakeover.client.renderers.base.DTRenderType;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.common.entities.projectile.ConjuredBall;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class ConjuredBallRenderer extends EntityRenderer<ConjuredBall> {
    private static final ResourceLocation TEXTURE = DungeonsTakeover.prefix("textures/entity/projectile/conjured_ball.png");

    private final ConjuredBallModel model;

    public ConjuredBallRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);

        this.model = new ConjuredBallModel(pContext.bakeLayer(DTModelLayers.CONJURED_BALL));
    }

    @Override
    public void render(ConjuredBall pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        pPoseStack.pushPose();
        pPoseStack.scale(-1.0F, -1.0F, 1.0F);

        float wrappedYawRot = Mth.lerp(pPartialTick, pEntity.yRotO, pEntity.getYRot());
        float pitchRot = Mth.lerp(pPartialTick, pEntity.xRotO, pEntity.getXRot());
        float offsetAge = (float) pEntity.tickCount + pPartialTick;

        this.model.setupAnim(pEntity, 0.0F, 0.0F, offsetAge, wrappedYawRot, pitchRot);

        pPoseStack.translate(0.0F, -1.55F, 0.0F);
        pPoseStack.mulPose(Axis.YP.rotationDegrees(wrappedYawRot));
        pPoseStack.mulPose(Axis.XP.rotationDegrees(pitchRot));

        VertexConsumer vertexConsumer = pBuffer.getBuffer(RenderType.entityTranslucentEmissive(this.getTextureLocation(pEntity)));
        this.model.renderToBuffer(pPoseStack, vertexConsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

        VertexConsumer glow = pBuffer.getBuffer(DTRenderType.glow(this.getTextureLocation(pEntity)));
        this.model.renderToBuffer(pPoseStack, glow, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

        pPoseStack.popPose();

        super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(ConjuredBall pEntity) {
        return TEXTURE;
    }
}

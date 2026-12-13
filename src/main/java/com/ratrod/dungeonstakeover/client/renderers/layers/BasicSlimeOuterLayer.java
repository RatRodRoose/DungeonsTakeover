package com.ratrod.dungeonstakeover.client.renderers.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ratrod.dungeonstakeover.client.models.entity.hostile.ConjuredSlimeModel;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class BasicSlimeOuterLayer extends RenderLayer<ConjuredSlime, ConjuredSlimeModel> {
    private final ConjuredSlimeModel model;

    public BasicSlimeOuterLayer(RenderLayerParent<ConjuredSlime, ConjuredSlimeModel> pRenderer, ConjuredSlimeModel pOuterModel) {
        super(pRenderer);

        this.model = pOuterModel;
    }

    @Override
    public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, ConjuredSlime pLivingEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        Minecraft minecraft = Minecraft.getInstance();
        boolean glowing = minecraft.shouldEntityAppearGlowing(pLivingEntity) && pLivingEntity.isInvisible();

        if (pLivingEntity.isInvisible() && !glowing) {
            return;
        }

        ResourceLocation texture = this.getTextureLocation(pLivingEntity);
        RenderType renderType = glowing ? RenderType.outline(texture) : RenderType.entityTranslucent(texture);
        VertexConsumer vertexConsumer = pBuffer.getBuffer(renderType);

        this.getParentModel().copyPropertiesTo(this.model);
        this.model.setupAnim(pLivingEntity, pLimbSwing, pLimbSwingAmount, pAgeInTicks, pNetHeadYaw, pHeadPitch);
        this.model.renderToBuffer(pPoseStack, vertexConsumer, pPackedLight, LivingEntityRenderer.getOverlayCoords(pLivingEntity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
    }
}

package com.ratrod.dungeonstakeover.client.renderers.hostile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.client.models.entity.hostile.ConjuredSlimeModel;
import com.ratrod.dungeonstakeover.client.renderers.layers.BasicSlimeOuterLayer;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class ConjuredSlimeRenderer extends MobRenderer<ConjuredSlime, ConjuredSlimeModel> {
    public static final ResourceLocation BASE_TEXTURE = DungeonsTakeover.prefix("textures/entity/hostile/conjured_slime.png");

    public ConjuredSlimeRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ConjuredSlimeModel(pContext.bakeLayer(DTModelLayers.CONJURED_SLIME)), 0.25F);

        this.addLayer(new BasicSlimeOuterLayer(this, new ConjuredSlimeModel(pContext.getModelSet().bakeLayer(DTModelLayers.CONJURED_SLIME_OUTER))));
    }

    @Override
    public void render(ConjuredSlime pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        this.shadowRadius = 0.25F * (float) pEntity.getSize();

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }

    @Override
    protected void scale(ConjuredSlime pLivingEntity, PoseStack pPoseStack, float pPartialTickTime) {
        float baseScale = 0.999F;

        pPoseStack.scale(baseScale, baseScale, baseScale);
        pPoseStack.translate(0.0F, 0.001F, 0.0F);

        float curSlimeSize = (float) pLivingEntity.getSize();
        float lerpedSquishFactor = Mth.lerp(pPartialTickTime, pLivingEntity.oSquish, pLivingEntity.squish) / (curSlimeSize * 0.5F + 1.0F);
        float finalSquishFactor = 1.0F / (lerpedSquishFactor + 1.0F);

        pPoseStack.scale(finalSquishFactor * curSlimeSize, 1.0F / finalSquishFactor * curSlimeSize, finalSquishFactor * curSlimeSize);
    }

    @Override
    public ResourceLocation getTextureLocation(ConjuredSlime pEntity) {
        return BASE_TEXTURE;
    }
}

package com.ratrod.dungeonstakeover.client.renderers.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.models.entity.boss.CorruptedCauldronModel;
import com.ratrod.dungeonstakeover.client.renderers.layers.CorruptedCauldronFireLayer;
import com.ratrod.dungeonstakeover.client.renderers.layers.CorruptedCauldronGlowLayer;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CorruptedCauldronRenderer extends MobRenderer<CorruptedCauldron, CorruptedCauldronModel> {
    public static final ResourceLocation TEXTURE = DungeonsTakeover.prefix("textures/entity/boss/corrupted_cauldron.png");

    public CorruptedCauldronRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new CorruptedCauldronModel(pContext.bakeLayer(DTModelLayers.CORRUPTED_CAULDRON)), 1.0F);

        this.addLayer(new CorruptedCauldronFireLayer(this, new CorruptedCauldronModel(pContext.bakeLayer(DTModelLayers.CORRUPTED_CAULDRON_FIRE))));
        this.addLayer(new CorruptedCauldronGlowLayer(this, CorruptedCauldronGlowLayer.EMISSIVE_1, CorruptedCauldronGlowLayer.EMISSIVE_2));
    }

    @Override
    public void render(CorruptedCauldron pEntity, float pEntityYaw, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        if (!pEntity.isDeadOrDying()) {
            super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);

            return;
        }

        int deathTime = pEntity.deathTime;
        int hurtTime = pEntity.hurtTime;

        pEntity.deathTime = 0;
        pEntity.hurtTime = 0;

        try {
            super.render(pEntity, pEntityYaw, pPartialTick, pPoseStack, pBuffer, pPackedLight);
        } finally {
            pEntity.deathTime = deathTime;
            pEntity.hurtTime = hurtTime;
        }
    }

    @Override
    public ResourceLocation getTextureLocation(CorruptedCauldron pEntity) {
        return TEXTURE;
    }
}

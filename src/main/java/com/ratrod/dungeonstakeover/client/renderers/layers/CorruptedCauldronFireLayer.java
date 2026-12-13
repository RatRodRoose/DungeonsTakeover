package com.ratrod.dungeonstakeover.client.renderers.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ratrod.dungeonstakeover.client.models.entity.boss.CorruptedCauldronModel;
import com.ratrod.dungeonstakeover.client.renderers.base.DTRenderType;
import com.ratrod.dungeonstakeover.client.renderers.misc.ConjuredFireTextures;
import com.ratrod.dungeonstakeover.client.textures.AnimatedTextures;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class CorruptedCauldronFireLayer extends RenderLayer<CorruptedCauldron, CorruptedCauldronModel> {
    private final CorruptedCauldronModel fireModel;

    public CorruptedCauldronFireLayer(RenderLayerParent<CorruptedCauldron, CorruptedCauldronModel> pParent, CorruptedCauldronModel pFireModel) {
        super(pParent);

        this.fireModel = pFireModel;
    }

    @Override
    public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, CorruptedCauldron pEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        AnimatedTextures.register(ConjuredFireTextures.TEXTURE);

        this.fireModel.setupAnim(pEntity, pLimbSwing, pLimbSwingAmount, pAgeInTicks, pNetHeadYaw, pHeadPitch);
        this.fireModel.renderFire(pPoseStack, pBuffer.getBuffer(DTRenderType.fire(ConjuredFireTextures.TEXTURE)), LightTexture.pack(15, 0), OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        this.fireModel.renderFire(pPoseStack, pBuffer.getBuffer(DTRenderType.glow(ConjuredFireTextures.TEXTURE)), LightTexture.pack(15, 0), OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
    }
}

package com.ratrod.dungeonstakeover.client.renderers.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.models.entity.boss.CorruptedCauldronModel;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class CorruptedCauldronGlowLayer extends RenderLayer<CorruptedCauldron, CorruptedCauldronModel> {
    public static final ResourceLocation EMISSIVE_1 = DungeonsTakeover.prefix("textures/entity/boss/corrupted_cauldron_glow_1.png");
    public static final ResourceLocation EMISSIVE_2 = DungeonsTakeover.prefix("textures/entity/boss/corrupted_cauldron_glow_2.png");

    private final ResourceLocation idleTexture;
    private final ResourceLocation actionTexture;

    public CorruptedCauldronGlowLayer(RenderLayerParent<CorruptedCauldron, CorruptedCauldronModel> pParent, ResourceLocation pIdleTexture, ResourceLocation pActionTexture) {
        super(pParent);

        this.idleTexture = pIdleTexture;
        this.actionTexture = pActionTexture;
    }

    @Override
    public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, CorruptedCauldron pEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        float glow = pEntity.getActionGlow(pPartialTick);

        if (glow < 1.0F) {
            this.getParentModel().renderBody(pPoseStack, pBuffer.getBuffer(RenderType.entityTranslucentEmissive(this.idleTexture, false)), LightTexture.pack(15, 0), OverlayTexture.NO_OVERLAY, Mth.clamp((int) ((1.0F - glow) * 255.0F), 0, 255) << 24 | 0xFFFFFF);
        }

        if (glow > 0.0F) {
            this.getParentModel().renderBody(pPoseStack, pBuffer.getBuffer(RenderType.entityTranslucentEmissive(this.actionTexture, false)), LightTexture.pack(15, 0), OverlayTexture.NO_OVERLAY, Mth.clamp((int) (glow * 255.0F), 0, 255) << 24 | 0xFFFFFF);
        }
    }
}

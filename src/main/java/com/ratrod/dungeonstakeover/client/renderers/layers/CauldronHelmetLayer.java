package com.ratrod.dungeonstakeover.client.renderers.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.models.armor.CauldronHelmetModel;
import com.ratrod.dungeonstakeover.client.renderers.base.DTRenderType;
import com.ratrod.dungeonstakeover.common.item.armor.CauldronHelmetItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CauldronHelmetLayer<T extends LivingEntity, M extends HumanoidModel<T>> extends RenderLayer<T, M> {
    public static final ResourceLocation TEXTURE = DungeonsTakeover.prefix("textures/item/cauldron_helmet.png");
    public static final ResourceLocation GLOW = DungeonsTakeover.prefix("textures/item/cauldron_helmet_glow.png");

    private final CauldronHelmetModel<T> model;

    public CauldronHelmetLayer(RenderLayerParent<T, M> pParent, EntityModelSet pModelSet) {
        super(pParent);

        this.model = new CauldronHelmetModel<>(pModelSet.bakeLayer(DTModelLayers.CAULDRON_HELMET));
    }

    @Override
    public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, T pEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        ItemStack stack = pEntity.getItemBySlot(EquipmentSlot.HEAD);

        if (!(stack.getItem() instanceof CauldronHelmetItem)) {
            return;
        }

        this.getParentModel().copyPropertiesTo(this.model);
        this.model.renderBody(pPoseStack, pBuffer.getBuffer(RenderType.armorCutoutNoCull(TEXTURE)), pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        this.model.renderToBuffer(pPoseStack, pBuffer.getBuffer(DTRenderType.glow(GLOW)), pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

        if (stack.hasFoil()) {
        this.model.renderToBuffer(pPoseStack, pBuffer.getBuffer(RenderType.armorEntityGlint()), pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        }
    }
}

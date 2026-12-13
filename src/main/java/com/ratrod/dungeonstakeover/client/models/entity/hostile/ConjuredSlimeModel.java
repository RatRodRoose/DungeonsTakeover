package com.ratrod.dungeonstakeover.client.models.entity.hostile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ratrod.dungeonstakeover.client.models.DTHierarchicalModel;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.jetbrains.annotations.NotNull;

public class ConjuredSlimeModel extends DTHierarchicalModel<ConjuredSlime> {
    private final ModelPart root;
    private final ModelPart slime;
    private final ModelPart inner;
    private final ModelPart outer;

    public ConjuredSlimeModel(ModelPart root) {
        super(root);

        this.root = root;
        this.slime = root.getChild("root").getChild("slime");
        this.inner = this.slime.getChild("inner");
        this.outer = this.slime.getChild("outer");
    }

    public static LayerDefinition createOuterBodyLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition rootPartDefinition = meshDefinition.getRoot();

        PartDefinition rootPart = rootPartDefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.25F, 16.75F, 0.225F));
        PartDefinition slimePart = rootPart.addOrReplaceChild("slime", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        slimePart.addOrReplaceChild("inner", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        slimePart.addOrReplaceChild("outer", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.25F, -0.75F, -0.225F));

        return LayerDefinition.create(meshDefinition, 80, 80);
    }

    public static LayerDefinition createInnerBodyLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition rootPartDefinition = meshDefinition.getRoot();

        PartDefinition rootPart = rootPartDefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.25F, 16.75F, 0.225F));
        PartDefinition slimePart = rootPart.addOrReplaceChild("slime", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        slimePart.addOrReplaceChild("inner", CubeListBuilder.create().texOffs(0, 32).addBox(-6.25F, -5.75F, -6.225F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(48, 32).addBox(-6.95F, -3.75F, -6.925F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(48, 40).addBox(2.45F, -3.75F, -6.925F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(-0.25F, 2.25F, -6.925F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        slimePart.addOrReplaceChild("outer", CubeListBuilder.create(), PartPose.offset(-0.25F, -0.75F, -0.225F));

        return LayerDefinition.create(meshDefinition, 80, 80);
    }

    @Override
    public void setupAnim(ConjuredSlime pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.animateManager(pEntity, pAgeInTicks);
    }

    @Override
    public void renderToBuffer(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        this.root.render(pPoseStack, pBuffer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}
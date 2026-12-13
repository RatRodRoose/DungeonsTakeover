package com.ratrod.dungeonstakeover.client.models.entity.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ratrod.dungeonstakeover.client.animations.boss.CorruptedCauldronAnimations;
import com.ratrod.dungeonstakeover.client.models.DTHierarchicalModel;
import com.ratrod.dungeonstakeover.client.renderers.base.FlatVertexConsumer;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class CorruptedCauldronModel extends DTHierarchicalModel<CorruptedCauldron> {

    private final ModelPart model;
    private final ModelPart wood;
    private final ModelPart upper_body;
    private final ModelPart lower_jaw;
    private final ModelPart upper_jaw;
    private final ModelPart left_handle;
    private final ModelPart right_handle;
    private final ModelPart right_eye;
    private final ModelPart left_eye;
    private final ModelPart liquid;
    private final ModelPart bone;
    private final ModelPart spoon;
    private final ModelPart fire;
    private final ModelPart fire_2;

    public CorruptedCauldronModel(ModelPart root) {
        super(root);

        this.model = root.getChild("root");
        this.wood = this.model.getChild("wood");
        this.upper_body = this.model.getChild("upper_body");
        this.lower_jaw = this.upper_body.getChild("lower_jaw");
        this.upper_jaw = this.upper_body.getChild("upper_jaw");
        this.left_handle = this.upper_jaw.getChild("left_handle");
        this.right_handle = this.upper_jaw.getChild("right_handle");
        this.right_eye = this.upper_jaw.getChild("right_eye");
        this.left_eye = this.upper_jaw.getChild("left_eye");
        this.liquid = this.upper_jaw.getChild("liquid");
        this.bone = this.upper_jaw.getChild("bone");
        this.spoon = this.bone.getChild("spoon");
        this.fire = this.model.getChild("fire");
        this.fire_2 = this.model.getChild("fire_2");
    }

    private static MeshDefinition createMesh() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(15.0F, 12.0F, -15.0F));

        PartDefinition wood = root.addOrReplaceChild("wood", CubeListBuilder.create().texOffs(1, 90).addBox(9.0F, -2.505F, -20.0F, 5.0F, 5.0F, 40.0F, new CubeDeformation(0.0F))
                .texOffs(92, 90).addBox(-2.5F, -2.505F, -20.0F, 5.0F, 5.0F, 40.0F, new CubeDeformation(0.0F))
                .texOffs(128, 0).addBox(-14.0F, -2.505F, -20.0F, 5.0F, 5.0F, 40.0F, new CubeDeformation(0.0F))
                .texOffs(129, 76).addBox(-20.0F, -2.495F, -14.0F, 40.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(105, 137).addBox(-20.0F, -2.495F, -2.5F, 40.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(105, 149).addBox(-20.0F, -2.495F, 9.0F, 40.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-15.0F, 9.495F, 15.0F));

        PartDefinition upper_body = root.addOrReplaceChild("upper_body", CubeListBuilder.create(), PartPose.offset(-15.0F, -4.0F, 15.0F));

        PartDefinition lower_jaw = upper_body.addOrReplaceChild("lower_jaw", CubeListBuilder.create().texOffs(0, 51).addBox(-16.0F, -1.995F, -16.0F, 32.0F, 7.0F, 32.0F, new CubeDeformation(0.0F))
                .texOffs(163, 220).addBox(-15.5F, 0.995F, -15.5F, 31.0F, 0.0F, 31.0F, new CubeDeformation(0.0F))
                .texOffs(179, 182).addBox(-15.5F, -2.0F, -16.0F, 0.0F, 4.0F, 32.0F, new CubeDeformation(0.0F))
                .texOffs(140, 179).addBox(-16.0F, -2.0F, 15.75F, 32.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.795F, 0.0F));

        PartDefinition cube_r1 = lower_jaw.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(179, 178).addBox(-1.0F, -2.0F, -16.0F, 0.0F, 3.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition upper_jaw = upper_body.addOrReplaceChild("upper_jaw", CubeListBuilder.create().texOffs(24, 186).addBox(-18.7917F, -9.5139F, -16.0417F, 32.0F, 20.0F, 32.0F, new CubeDeformation(0.0F))
                .texOffs(128, 46).addBox(-15.7917F, -12.5139F, -13.0417F, 26.0F, 3.0F, 26.0F, new CubeDeformation(0.0F))
                .texOffs(0, 136).addBox(-15.7817F, -12.5139F, -13.0417F, 0.0F, 10.0F, 26.0F, new CubeDeformation(0.0F))
                .texOffs(0, 136).addBox(10.1983F, -12.5139F, -13.0417F, 0.0F, 10.0F, 26.0F, new CubeDeformation(0.0F))
                .texOffs(0, 162).addBox(-15.7917F, -12.5139F, 12.9483F, 26.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 162).addBox(-15.7917F, -12.5139F, -13.0317F, 26.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(108, 173).addBox(-18.7917F, 7.6861F, -16.0417F, 32.0F, 0.0F, 32.0F, new CubeDeformation(0.0F))
                .texOffs(179, 182).addBox(-18.2917F, 5.4811F, -16.0417F, 0.0F, 4.0F, 32.0F, new CubeDeformation(0.0F))
                .texOffs(172, 195).addBox(-18.7917F, 5.4811F, 15.7083F, 32.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.7917F, -5.6861F, 0.0417F));

        PartDefinition cube_r2 = upper_jaw.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(179, 178).addBox(-1.0F, -2.0F, -16.0F, 0.0F, 3.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.7083F, 8.4811F, -0.0417F, 0.0F, 3.1416F, 0.0F));

        PartDefinition left_handle = upper_jaw.addOrReplaceChild("left_handle", CubeListBuilder.create().texOffs(36, 172).addBox(-0.5F, 0.1667F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(128, 87).addBox(-0.5F, -0.8333F, -5.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(146, 87).addBox(-0.5F, -0.8333F, 3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.7083F, -1.6806F, -0.0417F, 0.0F, 0.0F, -0.4363F));

        PartDefinition right_handle = upper_jaw.addOrReplaceChild("right_handle", CubeListBuilder.create(), PartPose.offset(-19.2212F, -1.6649F, -0.0417F));

        PartDefinition cube_r3 = right_handle.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(140, 87).addBox(-0.5F, -1.0F, -5.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(134, 87).addBox(-0.5F, -1.0F, 3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(18, 172).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0704F, 0.1511F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition right_eye = upper_jaw.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(152, 87).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-14.7917F, 6.4861F, -16.1417F));

        PartDefinition left_eye = upper_jaw.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(156, 87).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(8.2083F, 6.4861F, -16.1417F));

        PartDefinition liquid = upper_jaw.addOrReplaceChild("liquid", CubeListBuilder.create().texOffs(0, 136).addBox(-13.0F, 0.0F, -13.0F, 26.0F, 0.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.7917F, -8.5139F, -0.0417F));

        PartDefinition bone = upper_jaw.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-2.2917F, 9.9861F, 0.4583F));

        PartDefinition spoon = bone.addOrReplaceChild("spoon", CubeListBuilder.create().texOffs(62, 172).addBox(-0.6107F, -29.9809F, -30.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -28.9809F, -29.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -27.9809F, -28.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -26.9809F, -27.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -25.9809F, -26.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -24.9809F, -25.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -23.9809F, -24.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -22.9809F, -23.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -21.9809F, -22.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -20.9809F, -21.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -19.9809F, -20.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -18.9809F, -19.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -17.9809F, -18.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -16.9809F, -17.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -15.9809F, -16.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -14.9809F, -15.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -13.9809F, -14.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -12.9809F, -13.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -11.9809F, -12.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -10.9809F, -11.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 172).addBox(-0.6107F, -9.9809F, -10.0279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(54, 172).addBox(-0.6107F, -8.9809F, -9.0279F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 172).addBox(-0.6107F, -7.9809F, -8.0279F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -1.5708F, -0.7854F));

        PartDefinition fire = root.addOrReplaceChild("fire", CubeListBuilder.create().texOffs(0, 240).addBox(-8.0F, -12.0F, -17.0F, 16.0F, 17.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-15.0F, 3.0F, 15.0F));

        PartDefinition cube_r4 = fire.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 240).addBox(-8.0F, -12.0F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 17.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition fire_2 = root.addOrReplaceChild("fire_2", CubeListBuilder.create(), PartPose.offset(-15.0F, 3.0F, 15.0F));

        PartDefinition cube_r5 = fire_2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 240).addBox(-8.0F, -12.0F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition cube_r6 = fire_2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 240).addBox(-8.0F, -12.0F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

        return meshdefinition;
    }

    public static LayerDefinition createBodyLayer() {
        return LayerDefinition.create(createMesh(), 256, 256);
    }

    public static LayerDefinition createFireLayer() {
        return LayerDefinition.create(createMesh(), 32, 16);
    }

    public void renderBody(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        this.model.getAllParts().forEach((part) -> part.visible = true);
        this.fire.getAllParts().forEach((part) -> part.visible = false);
        this.fire_2.getAllParts().forEach((part) -> part.visible = false);
        this.model.render(pPoseStack, new FlatVertexConsumer(pBuffer), pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }

    public void renderFire(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        this.model.getAllParts().forEach((part) -> part.visible = false);
        this.model.visible = true;
        this.fire.getAllParts().forEach((part) -> part.visible = true);
        this.fire_2.getAllParts().forEach((part) -> part.visible = true);
        this.model.render(pPoseStack, new FlatVertexConsumer(pBuffer), pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }

    @Override
    public void renderToBuffer(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        this.renderBody(pPoseStack, pBuffer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }

    @Override
    public void setupAnim(CorruptedCauldron pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        this.model.getAllParts().forEach(ModelPart::resetPose);

        this.applyStatic(CorruptedCauldronAnimations.SCALE);
        this.animateManager(pEntity, pAgeInTicks);
    }
}

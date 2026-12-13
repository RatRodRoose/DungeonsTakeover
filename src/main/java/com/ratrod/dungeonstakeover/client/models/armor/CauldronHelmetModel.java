package com.ratrod.dungeonstakeover.client.models.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;

public class CauldronHelmetModel<E extends LivingEntity> extends HumanoidModel<E> {

    private final ModelPart helmet;
    private final ModelPart handle_left;
    private final ModelPart handle_right;
    private final ModelPart acid;
    private final ModelPart stick;

    public CauldronHelmetModel(ModelPart root) {
        super(root);

        ModelPart head = root.getChild("head");
        this.helmet = head.getChild("helmet");
        this.handle_left = head.getChild("handle_left");
        this.handle_right = head.getChild("handle_right");
        this.acid = head.getChild("acid");
        this.stick = head.getChild("stick");
    }

    public void renderBody(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        this.acid.visible = false;
        this.renderToBuffer(pPoseStack, pBuffer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
        this.acid.visible = true;
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));
        partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));
        partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);

        head.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(14, 43).addBox(-1.0F, -0.0833F, -3.5833F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-5.0F, -3.0833F, -3.5833F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 11).addBox(-5.0F, -2.0833F, -3.5833F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(22, 11).addBox(4.0F, -2.0833F, -3.5833F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 43).addBox(-5.0F, -0.0833F, -3.5833F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(4, 43).addBox(4.0F, -0.0833F, -3.5833F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(33, 35).addBox(-4.0F, -2.0833F, -3.5833F, 8.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(14, 46).addBox(-4.0F, 4.9167F, -3.5833F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(18, 46).addBox(3.0F, 4.9167F, -3.5833F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 28).addBox(-5.0F, -0.0833F, -2.5833F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 34).addBox(-5.0F, -0.0833F, -0.5833F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 34).addBox(4.0F, -0.0833F, -0.5833F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(8, 43).addBox(4.0F, -0.0833F, -2.5833F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 23).addBox(-4.5F, -5.0833F, -3.0833F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-3.5F, -5.0833F, -3.0833F, 7.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 3).addBox(-3.5F, -5.0833F, 4.9167F, 7.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(20, 23).addBox(3.5F, -5.0833F, -3.0833F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(32, 38).addBox(-4.0F, -2.0833F, 5.4167F, 8.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -5.9167F, -1.4167F));

        PartDefinition handle_left = head.addOrReplaceChild("handle_left", CubeListBuilder.create(), PartPose.offset(5.4362F, -6.154F, 0.0F));
        handle_left.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(44, 14).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(44, 17).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 6).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0638F, 0.154F, 1.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition handle_right = head.addOrReplaceChild("handle_right", CubeListBuilder.create(), PartPose.offset(-5.4362F, -6.154F, 0.0F));
        handle_right.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(44, 43).addBox(-0.5F, -1.0F, 2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(44, 20).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 23).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-0.0638F, 0.154F, -1.0F, 0.0F, 0.0F, 0.3927F));

        head.addOrReplaceChild("acid", CubeListBuilder.create().texOffs(-7, 57).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 0.0F));

        PartDefinition stick = head.addOrReplaceChild("stick", CubeListBuilder.create(), PartPose.offset(1.8536F, -10.5F, 1.8536F));
        stick.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(44, 11).addBox(1.5F, -4.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 43).addBox(0.5F, -3.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 43).addBox(-0.5F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 43).addBox(-1.5F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(20, 43).addBox(-2.5F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-0.3536F, 1.0F, -0.3536F, 0.0F, -0.7854F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}

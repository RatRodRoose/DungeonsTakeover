package com.ratrod.dungeonstakeover.client.models.entity.misc;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimationApplier;
import com.ratrod.dungeonstakeover.common.entities.misc.ArchIllagerApparition;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class ArchIllagerModel extends HierarchicalModel<ArchIllagerApparition> {

    private final ModelPart root;

    public ArchIllagerModel(ModelPart pRoot) {
        this.root = pRoot.getChild("root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(50, 11).addBox(-0.5F, 3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 15).addBox(-0.5F, 6.0F, -2.5F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 36).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -6.0F, -0.5F));

        root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(18, 50).addBox(-0.5F, 3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 50).addBox(-0.5F, 6.0F, -2.5F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 42).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, -6.0F, -0.5F));

        PartDefinition upper_body = root.addOrReplaceChild("upper_body", CubeListBuilder.create(), PartPose.offset(0.0F, -6.0929F, -0.4911F));

        PartDefinition body = upper_body.addOrReplaceChild("body", CubeListBuilder.create().texOffs(38, 0).addBox(-3.0F, -14.0F, -2.0F, 6.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0929F, 0.4911F));

        PartDefinition amulet = body.addOrReplaceChild("amulet", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        amulet.addOrReplaceChild("chain_l", CubeListBuilder.create().texOffs(0, 50).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -12.0F, -2.8F));

        amulet.addOrReplaceChild("chain_r", CubeListBuilder.create().texOffs(46, 48).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, -12.0F, -2.8F));

        amulet.addOrReplaceChild("jewel", CubeListBuilder.create().texOffs(6, 50).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, -3.0F));

        PartDefinition arm_l = upper_body.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(40, 29).addBox(0.0F, -1.75F, -1.6944F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(24, 47).addBox(1.0F, -0.75F, -0.6944F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -6.1571F, 0.1855F));

        PartDefinition staff = arm_l.addOrReplaceChild("staff", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -4.5833F, 1.0F, 1.0F, 18.0F, new CubeDeformation(0.0F))
                .texOffs(32, 47).addBox(-1.5F, -1.0F, -5.5833F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 6.25F, -0.1111F));

        staff.addOrReplaceChild("orb", CubeListBuilder.create().texOffs(36, 19).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, -9.0833F));

        upper_body.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(38, 11).addBox(-3.0F, -1.5F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(28, 47).addBox(-2.0F, -0.5F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -6.4071F, -0.0089F));

        PartDefinition head = upper_body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 19).addBox(-6.0F, -6.7857F, -2.85F, 12.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.1214F, -0.1589F));

        head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(40, 48).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.7857F, -2.85F));

        PartDefinition eye_l = head.addOrReplaceChild("eye_l", CubeListBuilder.create().texOffs(32, 51).addBox(-1.25F, -0.5F, 0.005F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.25F, -2.2857F, -2.865F));

        eye_l.addOrReplaceChild("iris_l", CubeListBuilder.create().texOffs(36, 29).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.25F, 0.0F, -0.005F));

        PartDefinition eye_r = head.addOrReplaceChild("eye_r", CubeListBuilder.create().texOffs(50, 17).addBox(-1.75F, -0.5F, 0.005F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.25F, -2.2857F, -2.865F));

        eye_r.addOrReplaceChild("iris_r", CubeListBuilder.create().texOffs(36, 30).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.25F, 0.0F, -0.005F));

        head.addOrReplaceChild("eyebrow_l", CubeListBuilder.create().texOffs(36, 31).addBox(0.0F, -2.25F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 18).addBox(-2.0F, -0.25F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -3.5357F, -2.86F));

        head.addOrReplaceChild("eyebrow_r", CubeListBuilder.create().texOffs(38, 18).addBox(-2.0F, -0.25F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 52).addBox(-2.0F, -2.25F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -3.5357F, -2.86F));

        head.addOrReplaceChild("crown", CubeListBuilder.create().texOffs(24, 32).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.7857F, 0.15F));

        upper_body.addOrReplaceChild("cloak", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.9071F, 1.9911F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(ArchIllagerApparition pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);

        ManagedAnimationApplier.apply(this, pEntity.getAnimationManager(), pAgeInTicks);
    }

    @Override
    public void renderToBuffer(PoseStack pPoseStack, VertexConsumer pVertexConsumer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        this.root.render(pPoseStack, pVertexConsumer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }
}

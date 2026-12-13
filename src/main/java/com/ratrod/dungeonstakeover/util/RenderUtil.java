package com.ratrod.dungeonstakeover.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.ratrod.dungeonstakeover.client.models.entity.misc.ArchIllagerModel;
import com.ratrod.dungeonstakeover.client.renderers.misc.ArchIllagerRenderer;
import com.ratrod.dungeonstakeover.common.entities.misc.ArchIllagerApparition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class RenderUtil {

    private RenderUtil() {
    }

    public static @Nullable Vec3 getBoneWorldPosition(Entity entity, String boneName, Vec3 localOffset, float partialTick) {
        EntityRenderer<?> renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(entity);
        PoseStack poseStack = new PoseStack();
        poseStack.translate(
                Mth.lerp(partialTick, entity.xOld, entity.getX()),
                Mth.lerp(partialTick, entity.yOld, entity.getY()),
                Mth.lerp(partialTick, entity.zOld, entity.getZ()));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.lerp(partialTick, entity.yRotO, entity.getYRot())));
        poseStack.scale(-1.0F, -1.0F, 1.0F);

        ModelPart root;

        if (renderer instanceof ArchIllagerRenderer archIllagerRenderer && entity instanceof ArchIllagerApparition apparition) {
            poseStack.translate(0.0F, -1.5F, 0.0F);

            ArchIllagerModel model = archIllagerRenderer.getModel();
            model.setupAnim(apparition, 0.0F, 0.0F, (float) apparition.tickCount + partialTick, 0.0F, 0.0F);
            root = model.root();
        } else if (renderer instanceof LivingEntityRenderer<?, ?> livingRenderer && entity instanceof LivingEntity livingEntity && livingRenderer.getModel() instanceof HierarchicalModel<?> hierarchicalModel) {
            poseStack.translate(0.0F, -1.501F, 0.0F);

            setupLivingAnim(hierarchicalModel, livingEntity, (float) livingEntity.tickCount + partialTick);
            root = hierarchicalModel.root();
        } else {
            return null;
        }

        Matrix4f boneMatrix = findBoneMatrix(root, boneName, poseStack);

        if (boneMatrix == null) {
            return null;
        }

        Vector3f bonePos = boneMatrix.transformPosition(new Vector3f((float) localOffset.x, (float) localOffset.y, (float) localOffset.z));
        return new Vec3(bonePos.x, bonePos.y, bonePos.z);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void setupLivingAnim(HierarchicalModel<?> model, LivingEntity entity, float ageInTicks) {
        ((EntityModel) model).setupAnim(entity, 0.0F, 0.0F, ageInTicks, 0.0F, 0.0F);
    }

    private static @Nullable Matrix4f findBoneMatrix(ModelPart root, String boneName, PoseStack poseStack) {
        String bonePath = "/" + boneName;
        Matrix4f[] result = new Matrix4f[1];

        root.visit(poseStack, (pose, path, index, cube) -> {
            if (result[0] == null && path.endsWith(bonePath)) {
                result[0] = new Matrix4f(pose.pose());
            }
        });

        return result[0];
    }
}

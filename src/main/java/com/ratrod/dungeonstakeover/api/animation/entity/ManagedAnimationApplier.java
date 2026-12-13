package com.ratrod.dungeonstakeover.api.animation.entity;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.world.entity.AnimationState;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.function.Supplier;

public final class ManagedAnimationApplier {

    private static final Vector3f ANIMATION_VECTOR_CACHE = new Vector3f();

    private ManagedAnimationApplier() {
    }

    public static void apply(HierarchicalModel<?> pModel, @Nullable AnimationManager<?> pManager, float pAgeInTicks) {
        if (pManager == null) {
            return;
        }

        for (ManagedAnimation animation : pManager.getAnimationMap().values()) {
            AnimationDefinition definition = resolveDefinition(animation);

            if (definition == null) {
                continue;
            }

            AnimationState state = animation.getState();

            if (!state.isStarted()) {
                continue;
            }

            state.updateTime(pAgeInTicks, 1.0F);
            KeyframeAnimations.animate(pModel, definition, state.getAccumulatedTime(), 1.0F, ANIMATION_VECTOR_CACHE);
        }
    }

    public static void applyScaled(HierarchicalModel<?> pModel, AnimationDefinition pDefinition, float pAgeInTicks, float pSpeed, float pScale) {
        KeyframeAnimations.animate(pModel, pDefinition, (long) (pAgeInTicks * 50.0F * pSpeed), Math.max(0.0F, pScale), ANIMATION_VECTOR_CACHE);
    }

    private static @Nullable AnimationDefinition resolveDefinition(ManagedAnimation pAnimation) {
        Supplier<AnimationDefinition> definition = pAnimation.getClientDefinition().get();
        return definition == null ? null : definition.get();
    }
}

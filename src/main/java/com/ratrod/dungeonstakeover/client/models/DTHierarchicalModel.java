package com.ratrod.dungeonstakeover.client.models;

import com.ratrod.dungeonstakeover.common.entities.DTEntity;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimationApplier;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;

public abstract class DTHierarchicalModel<E extends LivingEntity & DTEntity<E>> extends HierarchicalModel<E> {

    private final ModelPart root;

    protected DTHierarchicalModel(ModelPart root) {
        this.root = root;
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    public void animateManager(E entity, float ageInTicks) {
        ManagedAnimationApplier.apply(this, entity.getAnimationManager(), ageInTicks);
    }

    protected void animateScaled(AnimationDefinition animationDefinition, float ageInTicks, float speed, float scale) {
        ManagedAnimationApplier.applyScaled(this, animationDefinition, ageInTicks, speed, scale);
    }
}
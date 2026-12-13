package com.ratrod.dungeonstakeover.api.animation.entity;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.world.entity.AnimationState;

import java.util.function.Supplier;

public class ManagedAnimation {
    private final AnimationState state = new AnimationState();
    private final AnimationManager<?> manager;
    private final Supplier<Supplier<AnimationDefinition>> clientDefinition;
    private int id = -1;

    public ManagedAnimation(ManagedAnimationHost host, Supplier<Supplier<AnimationDefinition>> clientDefinition) {
        this.manager = host.getAnimationManager();
        if (manager == null) {
            throw new IllegalStateException("AnimationManager is null");
        }
        this.clientDefinition = clientDefinition;
        this.manager.registerAnimation(this);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public AnimationState getState() {
        return state;
    }

    public Supplier<Supplier<AnimationDefinition>> getClientDefinition() {
        return clientDefinition;
    }

    public void start() {
        this.manager.startAnimation(this);
    }

    public void forceStart() {
        this.manager.forceStartAnimation(this);
    }

    public void stop() {
        this.manager.stopAnimation(this);
    }
}
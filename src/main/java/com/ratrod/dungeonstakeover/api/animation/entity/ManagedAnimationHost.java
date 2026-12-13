package com.ratrod.dungeonstakeover.api.animation.entity;

import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public interface ManagedAnimationHost {

    @Nullable
    Level level();

    int tickCount();

    @Nullable
    AnimationManager<?> getAnimationManager();

    void broadcastAnimationState(int animationId, AnimationCall action);
}
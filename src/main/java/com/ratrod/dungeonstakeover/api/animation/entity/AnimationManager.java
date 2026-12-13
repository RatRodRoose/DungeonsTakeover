package com.ratrod.dungeonstakeover.api.animation.entity;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class AnimationManager<T extends ManagedAnimationHost> {

    private final T host;
    private final Int2ObjectOpenHashMap<ManagedAnimation> animationMap = new Int2ObjectOpenHashMap<>();
    private int registeringId;

    public AnimationManager(T host) {
        this.host = host;
    }

    public void registerAnimation(ManagedAnimation animation) {
        animation.setId(this.registeringId++);
        this.animationMap.put(animation.getId(), animation);
    }

    public void startAnimation(ManagedAnimation animation) {
        this.applyAnimation(animation, AnimationCall.START);
    }

    public void forceStartAnimation(ManagedAnimation animation) {
        this.applyAnimation(animation, AnimationCall.FORCE_START);
    }

    public void stopAnimation(ManagedAnimation animation) {
        this.applyAnimation(animation, AnimationCall.STOP);
    }

    private void applyAnimation(ManagedAnimation animation, AnimationCall action) {
        Level level = this.host.getLevel();

        if (level != null && !level.isClientSide()) {
            this.host.broadcastAnimationState(animation.getId(), action);
            return;
        }

        switch (action) {
            case START -> animation.getState().startIfStopped(this.host.tickCount());
            case FORCE_START -> {
                for (ManagedAnimation other : this.animationMap.values()) {
                    if (other != animation) {
                        other.getState().stop();
                    }
                }

                animation.getState().start(this.host.tickCount());
            }
            case STOP -> animation.getState().stop();
        }
    }

    @Nullable
    public ManagedAnimation getAnimation(int id) {
        return this.animationMap.get(id);
    }

    public Int2ObjectOpenHashMap<ManagedAnimation> getAnimationMap() {
        return this.animationMap;
    }
}
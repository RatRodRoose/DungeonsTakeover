package com.ratrod.dungeonstakeover.common.entities;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import org.jetbrains.annotations.Nullable;

public record BossMusicTheme(@Nullable Holder<SoundEvent> start, int startTicks, @Nullable Holder<SoundEvent> loop, @Nullable Holder<SoundEvent> end) {

    public BossMusicTheme {
        if (start != null && startTicks <= 0) {
            throw new IllegalArgumentException("A start track needs its length in ticks");
        }
    }
}

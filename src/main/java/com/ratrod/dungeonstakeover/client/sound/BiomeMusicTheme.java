package com.ratrod.dungeonstakeover.client.sound;

import com.ratrod.dungeonstakeover.client.misc.BiomePresence;
import com.ratrod.dungeonstakeover.registry.DTBiomes;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public final class BiomeMusicTheme {
    private static final List<BiomeMusicTheme> THEMES = new ArrayList<>();

    public static final BiomeMusicTheme SOGGY_SWAMP = new BiomeMusicTheme(() -> DTBiomes.SOGGY_SWAMP, () -> Level.OVERWORLD, () -> DTSoundEvents.SOGGY_SWAMP_MUSIC);

    private final Supplier<ResourceKey<Biome>> biome;
    private final Supplier<ResourceKey<Level>> dimension;
    private final Supplier<? extends Holder<SoundEvent>> sound;

    public BiomeMusicTheme(Supplier<ResourceKey<Biome>> biome, Supplier<ResourceKey<Level>> dimension, Supplier<? extends Holder<SoundEvent>> sound) {
        this.biome = biome;
        this.dimension = dimension;
        this.sound = sound;
        THEMES.add(this);
    }

    public static @Nullable BiomeMusicTheme find(Level level, BlockPos pos) {
        for (BiomeMusicTheme theme : THEMES) {
            if (theme.matches(level, pos)) {
                return theme;
            }
        }

        return null;
    }

    public boolean matches(Level level, BlockPos pos) {
        return level.dimension() == this.dimension.get() && BiomePresence.isIn(level, pos, this.biome.get());
    }

    public Holder<SoundEvent> sound() {
        return this.sound.get();
    }
}

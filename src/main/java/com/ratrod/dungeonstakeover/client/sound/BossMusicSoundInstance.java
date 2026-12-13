package com.ratrod.dungeonstakeover.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public class BossMusicSoundInstance extends AbstractTickableSoundInstance {
    private final int length;
    private int ticksPlayed;
    private float targetVolume = 1.0F;
    private boolean silent;

    public BossMusicSoundInstance(SoundEvent pSound, boolean looping, int length) {
        super(pSound, SoundSource.MUSIC, SoundInstance.createUnseededRandom());

        this.length = length;
        this.looping = looping;
        this.relative = true;
    }

    @Override
    public void tick() {
        if (!this.looping) {
            this.ticksPlayed++;
        }

        if (this.targetVolume < this.volume) {
            this.volume = Math.max(this.targetVolume, this.volume - 1.0F / 40.0F);
        } else if (this.targetVolume > this.volume) {
            this.volume = Math.min(this.targetVolume, this.volume + 1.0F / 40.0F);
        }
    }

    @Override
    public boolean canStartSilent() {
        return true;
    }

    public boolean isFinished() {
        return !this.looping && this.length > 0 && this.ticksPlayed >= this.length;
    }

    public boolean isSilent() {
        return this.silent;
    }

    public void fadeOut() {
        this.silent = true;
        this.targetVolume = 0.0F;
    }

    public void cancelFade() {
        this.silent = false;
        this.targetVolume = 1.0F;
    }
}

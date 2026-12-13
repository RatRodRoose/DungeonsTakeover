package com.ratrod.dungeonstakeover.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public class BiomeMusicSoundInstance extends AbstractTickableSoundInstance {
    private float targetVolume = 0.0F;
    private boolean fadingOut;

    public BiomeMusicSoundInstance(SoundEvent pSound) {
        super(pSound, SoundSource.MUSIC, SoundInstance.createUnseededRandom());

        this.looping = true;
        this.relative = true;
        this.volume = 0.0F;
    }

    @Override
    public void tick() {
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

    public void fadeIn() {
        this.targetVolume = 0.3F;
        this.fadingOut = false;
    }

    public void fadeOut() {
        this.targetVolume = 0.0F;
        this.fadingOut = true;
    }

    public boolean isFadingOut() {
        return this.fadingOut;
    }

    public boolean isFadeComplete() {
        return this.fadingOut && this.volume <= 0.0F;
    }
}

package com.ratrod.dungeonstakeover.client.sound;

import com.ratrod.dungeonstakeover.registry.DTMobEffects;
import net.minecraft.client.resources.sounds.EntityBoundSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

public class MushroomizedEffectSound extends EntityBoundSoundInstance {
    private final LivingEntity entity;

    public MushroomizedEffectSound(SoundEvent pSoundEvent, LivingEntity pEntity) {
        super(pSoundEvent, SoundSource.AMBIENT, 0.5F, 1.0F, pEntity, pEntity.level().getRandom().nextLong());
        this.entity = pEntity;
        this.looping = true;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.entity.hasEffect(DTMobEffects.MUSHROOMIZED.value())) {
            this.stop();
        }
    }
}

package com.ratrod.dungeonstakeover.client.sound;

import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;

import java.util.Map;
import java.util.WeakHashMap;

public final class MushroomizedEffectSoundHandler {
    private static final Map<LivingEntity, MushroomizedEffectSound> ACTIVE_SOUNDS = new WeakHashMap<>();

    private MushroomizedEffectSoundHandler() {
    }

    public static void tick(LivingEntity pEntity) {
        Minecraft minecraft = Minecraft.getInstance();
        MushroomizedEffectSound sound = ACTIVE_SOUNDS.get(pEntity);

        if (sound == null || !minecraft.getSoundManager().isActive(sound)) {
            sound = new MushroomizedEffectSound(DTSoundEvents.MUSHROOMIZED.value(), pEntity);
            ACTIVE_SOUNDS.put(pEntity, sound);
            minecraft.getSoundManager().play(sound);
        }
    }
}

package com.ratrod.dungeonstakeover.mixin.client;

import com.ratrod.dungeonstakeover.client.sound.BiomeMusic;
import com.ratrod.dungeonstakeover.client.sound.BossMusic;
import net.minecraft.client.sounds.MusicManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MusicManager.class)
public abstract class MusicManagerMixin {

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void dungeonstakeover$suppressVanillaMusic(CallbackInfo pCallbackInfo) {
        if (BossMusic.isPlaying() || BiomeMusic.isActive()) {
            ((MusicManager) (Object) this).stopPlaying();
            pCallbackInfo.cancel();
        }
    }
}

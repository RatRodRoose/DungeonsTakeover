package com.ratrod.dungeonstakeover.mixin;

import com.ratrod.dungeonstakeover.common.worldgen.biome.definition.BiomeDefinitions;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MultiNoiseBiomeSource.class, priority = 500)
public abstract class MultiNoiseBiomeSourceMixin {
    @Inject(method = "getNoiseBiome(IIILnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/core/Holder;", at = @At("HEAD"), cancellable = true)
    private void dungeonstakeover$resolveBiome(int pX, int pY, int pZ, Climate.Sampler pSampler, CallbackInfoReturnable<Holder<Biome>> pCallbackInfo) {
        Holder<Biome> resolved = BiomeDefinitions.resolve((BiomeSource) (Object) this, pX, pY, pZ, pSampler);
        if (resolved != null) {
            pCallbackInfo.setReturnValue(resolved);
        }
    }
}

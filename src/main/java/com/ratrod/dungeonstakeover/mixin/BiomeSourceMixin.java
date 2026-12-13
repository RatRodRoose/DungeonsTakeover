package com.ratrod.dungeonstakeover.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ratrod.dungeonstakeover.common.worldgen.biome.definition.BiomeDefinitions;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Set;

@Mixin(BiomeSource.class)
public abstract class BiomeSourceMixin {
    @ModifyReturnValue(method = "possibleBiomes", at = @At("RETURN"))
    private Set<Holder<Biome>> dungeonstakeover$extendPossibleBiomes(Set<Holder<Biome>> pOriginal) {
        return BiomeDefinitions.extendPossibleBiomes((BiomeSource) (Object) this, pOriginal);
    }
}

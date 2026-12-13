package com.ratrod.dungeonstakeover.mixin;

import com.ratrod.dungeonstakeover.misc.IMixinParticleEmitterInfo;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ParticleEmitterInfo.class, remap = false)
public abstract class ParticleEmitterInfoMixin implements IMixinParticleEmitterInfo {

    @Unique
    private @Nullable String dt$boundBone;

    @Override
    public void dt$setBoundBone(@Nullable String boneName) {
        this.dt$boundBone = boneName;
    }

    @Override
    public @Nullable String dt$getBoundBone() {
        return this.dt$boundBone;
    }

    @Inject(method = "copyTo", at = @At("TAIL"))
    private void dt$copyTo(ParticleEmitterInfo target, CallbackInfo ci) {
        if (target instanceof IMixinParticleEmitterInfo mixinTarget) {
            mixinTarget.dt$setBoundBone(this.dt$boundBone);
        }
    }

    @Inject(method = "encode", at = @At("TAIL"))
    private void dt$encode(FriendlyByteBuf buf, CallbackInfo ci) {
        buf.writeBoolean(this.dt$boundBone != null);

        if (this.dt$boundBone != null) {
            buf.writeUtf(this.dt$boundBone);
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/network/FriendlyByteBuf;)V", at = @At("TAIL"))
    private void dt$decode(FriendlyByteBuf buf, CallbackInfo ci) {
        if (buf.readBoolean()) {
            this.dt$boundBone = buf.readUtf();
        }
    }
}

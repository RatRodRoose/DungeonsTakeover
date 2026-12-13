package com.ratrod.dungeonstakeover.mixin;

import com.ratrod.dungeonstakeover.misc.IMixinParticleEmitterInfo;
import com.ratrod.dungeonstakeover.util.RenderUtil;
import mod.chloeprime.aaaparticles.api.client.effekseer.ParticleEmitter;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ParticleEmitterInfo.class, remap = false)
public abstract class ParticleEmitterInfoMixin implements IMixinParticleEmitterInfo {

    @Shadow
    protected double esX;

    @Shadow
    protected double esY;

    @Shadow
    protected double esZ;

    @Shadow
    public abstract boolean isEntitySpaceRelativePosSet();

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
    private void copyTo(ParticleEmitterInfo target, CallbackInfo ci) {
        if (target instanceof IMixinParticleEmitterInfo mixinTarget) {
            mixinTarget.dt$setBoundBone(this.dt$boundBone);
        }
    }

    @Inject(method = "encode", at = @At("TAIL"))
    private void encode(FriendlyByteBuf buf, CallbackInfo ci) {
        buf.writeBoolean(this.dt$boundBone != null);
        if (this.dt$boundBone != null) {
            buf.writeUtf(this.dt$boundBone);
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/network/FriendlyByteBuf;)V", at = @At("TAIL"))
    private void decode(FriendlyByteBuf buf, CallbackInfo ci) {
        if (buf.readBoolean()) {
            this.dt$boundBone = buf.readUtf();
        }
    }

    @Inject(method = "lambda$spawnInWorld$1", at = @At("HEAD"), cancellable = true)
    private void bindToBone(boolean useEntitySpace, boolean useHeadSpace, float partialTicks, float rotZ, boolean useVelAsRot, float baseX, float baseY, float baseZ, ParticleEmitter emitter, Entity entity, CallbackInfo ci) {
        if (this.dt$boundBone != null) {
            Vec3 localOffset = this.isEntitySpaceRelativePosSet() ? new Vec3(this.esX, this.esY, this.esZ) : Vec3.ZERO;
            Vec3 boneWorldPos = RenderUtil.getBoneWorldPosition(entity, this.dt$boundBone, localOffset, partialTicks);
            if (boneWorldPos != null) {
                emitter.setPosition(
                        (float) boneWorldPos.x + baseX,
                        (float) boneWorldPos.y + baseY,
                        (float) boneWorldPos.z + baseZ
                );
                ci.cancel();
            }
        }
    }
}
package com.ratrod.dungeonstakeover.mixin.client;

import com.ratrod.dungeonstakeover.util.RenderUtil;
import com.ratrod.dungeonstakeover.misc.IMixinParticleEmitterInfo;
import mod.chloeprime.aaaparticles.api.client.effekseer.ParticleEmitter;
import mod.chloeprime.aaaparticles.api.common.ParticleEmitterInfo;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ParticleEmitterInfo.class, remap = false)
public abstract class ParticleEmitterInfoClientMixin {

    @Shadow
    protected double esX;

    @Shadow
    protected double esY;

    @Shadow
    protected double esZ;

    @Shadow
    public abstract boolean isEntitySpaceRelativePosSet();

    @Inject(method = "lambda$spawnInWorld$1", at = @At("HEAD"), cancellable = true)
    private void dt$bindToBone(boolean useEntitySpace, boolean useHeadSpace, float partialTicks, float rotZ, boolean useVelAsRot, float baseX, float baseY, float baseZ, ParticleEmitter emitter, Entity entity, CallbackInfo ci) {
        String boundBone = ((IMixinParticleEmitterInfo) (Object) this).dt$getBoundBone();

        if (boundBone == null || !entity.isAlive()) {
            return;
        }

        Vec3 localOffset = this.isEntitySpaceRelativePosSet() ? new Vec3(this.esX, this.esY, this.esZ) : Vec3.ZERO;
        Vec3 boneWorldPos = RenderUtil.getBoneWorldPosition(entity, boundBone, localOffset, partialTicks);

        if (boneWorldPos == null) {
            return;
        }

        emitter.setPosition(
                (float) boneWorldPos.x + baseX,
                (float) boneWorldPos.y + baseY,
                (float) boneWorldPos.z + baseZ
        );
        ci.cancel();
    }
}

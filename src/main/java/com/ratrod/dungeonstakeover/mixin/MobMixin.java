package com.ratrod.dungeonstakeover.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ratrod.dungeonstakeover.util.MinionUtil;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Mob.class)
public abstract class MobMixin {

    @ModifyReturnValue(method = "isSunBurnTick()Z", at = @At("RETURN"))
    private boolean dungeonstakeover$isSunBurnTick(boolean pOriginal) {
        return pOriginal && !MinionUtil.isSunImmune((Mob) (Object) this);
    }
}

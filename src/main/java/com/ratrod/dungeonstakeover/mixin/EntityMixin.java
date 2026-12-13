package com.ratrod.dungeonstakeover.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ratrod.dungeonstakeover.util.MinionUtil;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @ModifyReturnValue(method = "isAlliedTo(Lnet/minecraft/world/entity/Entity;)Z", at = @At("RETURN"))
    private boolean dungeonstakeover$isAlliedTo(boolean pOriginal, Entity pEntity) {
        return pOriginal || MinionUtil.areAllied((Entity) (Object) this, pEntity);
    }
}

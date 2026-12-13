package com.ratrod.dungeonstakeover.mixin;

import com.ratrod.dungeonstakeover.common.item.armor.CauldronHelmetItem;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @ModifyVariable(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), argsOnly = true)
    private MobEffectInstance dungeonstakeover$extendBeneficialEffect(MobEffectInstance pEffectInstance) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (pEffectInstance.getDuration() <= 0 || !pEffectInstance.getEffect().value().isBeneficial() || !(entity.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof CauldronHelmetItem)) {
            return pEffectInstance;
        }

        return new MobEffectInstance(pEffectInstance.getEffect(), Mth.floor(pEffectInstance.getDuration() * CauldronHelmetItem.beneficialEffectDurationMultiplier()), pEffectInstance.getAmplifier(), pEffectInstance.isAmbient(), pEffectInstance.isVisible(), pEffectInstance.showIcon(), null);
    }
}

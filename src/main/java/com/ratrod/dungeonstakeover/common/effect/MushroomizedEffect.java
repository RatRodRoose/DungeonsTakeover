package com.ratrod.dungeonstakeover.common.effect;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.sound.MushroomizedEffectSoundHandler;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class MushroomizedEffect extends MobEffect {

    public MushroomizedEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x9B4FCF);
        this.addAttributeModifier(Attributes.MOVEMENT_SPEED, DungeonsTakeover.prefix("effect.mushroomized.movement_speed"), DTConfigManager.COMMON.deathcapMushroomizedSpeedBonus.get(), AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        this.addAttributeModifier(Attributes.ATTACK_SPEED, DungeonsTakeover.prefix("effect.mushroomized.attack_speed"), DTConfigManager.COMMON.deathcapMushroomizedAttackSpeedBonus.get(), AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int pDuration, int pAmplifier) {
        return pDuration % 4 == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        if (pLivingEntity.level().isClientSide) {
            MushroomizedEffectSoundHandler.tick(pLivingEntity);
        } else {
            AAALevel.addParticle(pLivingEntity.level(), DTEffeks.MUSHROOMIZED_AURA.clone().scale(0.5F));
        }

        return true;
    }
}
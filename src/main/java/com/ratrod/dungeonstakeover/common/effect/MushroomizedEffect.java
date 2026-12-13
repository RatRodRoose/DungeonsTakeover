package com.ratrod.dungeonstakeover.common.effect;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.sound.MushroomizedEffectSoundHandler;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class MushroomizedEffect extends MobEffect {
    private static final UUID MOVEMENT_SPEED_MODIFIER_UUID = UUID.nameUUIDFromBytes(DungeonsTakeover.prefix("effect.mushroomized.movement_speed").toString().getBytes(StandardCharsets.UTF_8));
    private static final UUID ATTACK_SPEED_MODIFIER_UUID = UUID.nameUUIDFromBytes(DungeonsTakeover.prefix("effect.mushroomized.attack_speed").toString().getBytes(StandardCharsets.UTF_8));

    public MushroomizedEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x9B4FCF);
    }

    @Override
    public void addAttributeModifiers(LivingEntity pLivingEntity, AttributeMap pAttributeMap, int pAmplifier) {
        addModifier(pAttributeMap, Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED_MODIFIER_UUID, "effect.mushroomized.movement_speed", DTConfigManager.COMMON.deathcapMushroomizedSpeedBonus.get(), pAmplifier);
        addModifier(pAttributeMap, Attributes.ATTACK_SPEED, ATTACK_SPEED_MODIFIER_UUID, "effect.mushroomized.attack_speed", DTConfigManager.COMMON.deathcapMushroomizedAttackSpeedBonus.get(), pAmplifier);
    }

    @Override
    public void removeAttributeModifiers(LivingEntity pLivingEntity, AttributeMap pAttributeMap, int pAmplifier) {
        removeModifier(pAttributeMap, Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED_MODIFIER_UUID);
        removeModifier(pAttributeMap, Attributes.ATTACK_SPEED, ATTACK_SPEED_MODIFIER_UUID);
    }

    private static void addModifier(AttributeMap pAttributeMap, Attribute pAttribute, UUID pUuid, String pName, double pAmount, int pAmplifier) {
        AttributeInstance instance = pAttributeMap.getInstance(pAttribute);

        if (instance == null) {
            return;
        }

        instance.removeModifier(pUuid);
        instance.addTransientModifier(new AttributeModifier(pUuid, DungeonsTakeover.prefix(pName).toString(), pAmount * (pAmplifier + 1), AttributeModifier.Operation.MULTIPLY_TOTAL));
    }

    private static void removeModifier(AttributeMap pAttributeMap, Attribute pAttribute, UUID pUuid) {
        AttributeInstance instance = pAttributeMap.getInstance(pAttribute);

        if (instance != null) {
            instance.removeModifier(pUuid);
        }
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return pDuration % 4 == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        if (pLivingEntity.level().isClientSide) {
            MushroomizedEffectSoundHandler.tick(pLivingEntity);
        } else {
            AAALevel.addParticle(pLivingEntity.level(), DTEffeks.MUSHROOMIZED_AURA.clone().scale(0.5F));
        }
    }
}

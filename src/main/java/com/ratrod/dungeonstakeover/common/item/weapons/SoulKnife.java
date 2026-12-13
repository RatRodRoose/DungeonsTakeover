package com.ratrod.dungeonstakeover.common.item.weapons;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

public class SoulKnife extends SwordItem {
    public SoulKnife(Properties pProperties) {
        super(Tiers.DIAMOND, 3, -2.4F, pProperties);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot pSlot) {
        if (pSlot != EquipmentSlot.MAINHAND) {
            return super.getDefaultAttributeModifiers(pSlot);
        }

        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", DTConfigManager.COMMON.soulKnifeAttackDamage.get() + Tiers.DIAMOND.getAttackDamageBonus(), AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Weapon modifier", -DTConfigManager.COMMON.soulKnifeAttackSpeed.get(), AttributeModifier.Operation.ADDITION));

        double soulGathering = DTConfigManager.COMMON.soulKnifeSoulGathering.get();

        if (soulGathering > 0.0D) {
            builder.put(DTAttributes.SOUL_GATHERING.value(), new AttributeModifier(DungeonsTakeover.prefix("soul_knife").toString(), soulGathering, AttributeModifier.Operation.ADDITION));
        }

        return builder.build();
    }
}

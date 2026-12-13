package com.ratrod.dungeonstakeover.common.item.weapons;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

public class SoulKnife extends SwordItem {

    public SoulKnife(Properties pProperties) {
        super(Tiers.DIAMOND, pProperties.attributes(SwordItem.createAttributes(Tiers.DIAMOND, DTConfigManager.COMMON.soulKnifeAttackDamage.get().floatValue(), -DTConfigManager.COMMON.soulKnifeAttackSpeed.get().floatValue()).withModifierAdded(DTAttributes.SOUL_GATHERING, new AttributeModifier(DungeonsTakeover.prefix("soul_knife"), DTConfigManager.COMMON.soulKnifeSoulGathering.get(), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)));
    }
}

package com.ratrod.dungeonstakeover.common.item.armor;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.item.UniqueItem;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTArmorMaterials;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.ArrayList;
import java.util.List;

public class CauldronHelmetItem extends ArmorItem implements UniqueItem {

    public CauldronHelmetItem() {
        super(DTArmorMaterials.CAULDRON_HELMET, Type.HELMET, new Properties().durability(DTArmorMaterials.durabilityForType(DTConfigManager.COMMON.cauldronHelmetDurability.get(), Type.HELMET)).rarity(Rarity.RARE).fireResistant());
    }

    public static float beneficialEffectDurationMultiplier() {
        return DTConfigManager.COMMON.cauldronHelmetBeneficialEffectMultiplier.get().floatValue();
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack pStack) {
        ItemAttributeModifiers modifiers = super.getDefaultAttributeModifiers(pStack);
        double soulGathering = DTConfigManager.COMMON.cauldronHelmetSoulGathering.get();

        if (soulGathering <= 0.0D) {
            return modifiers;
        }

        return modifiers.withModifierAdded(DTAttributes.SOUL_GATHERING, new AttributeModifier(DungeonsTakeover.prefix("cauldron_helmet"), soulGathering, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HEAD);
    }

    @Override
    public void appendHoverText(ItemStack pStack, TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
        int durationBonus = Math.round((beneficialEffectDurationMultiplier() - 1.0F) * 100);
        int soulGathering = (int) Math.round(DTConfigManager.COMMON.cauldronHelmetSoulGathering.get());
        List<Component> details = new ArrayList<>();
        details.add(Component.translatable("tooltip.dungeonstakeover.unique.steeping.description", durationBonus).withStyle(ChatFormatting.GRAY));

        if (soulGathering > 0) {
            details.add(Component.translatable("tooltip.dungeonstakeover.artifact.soul_gathering", soulGathering).withStyle(ChatFormatting.AQUA));
        }

        UniqueItem.appendPassive(pTooltipComponents, "tooltip.dungeonstakeover.unique.steeping", pTooltipFlag.hasShiftDown(), details);
    }
}

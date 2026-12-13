package com.ratrod.dungeonstakeover.common.item.armor;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.extensions.CauldronHelmetExtensions;
import com.ratrod.dungeonstakeover.common.item.UniqueItem;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTArmorMaterials;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class CauldronHelmetItem extends ArmorItem implements UniqueItem {
    public CauldronHelmetItem() {
        super(DTArmorMaterials.CAULDRON_HELMET, Type.HELMET, new Properties().durability(DTArmorMaterials.durabilityForType(33, Type.HELMET)).rarity(Rarity.RARE).fireResistant());
    }

    @Override
    public int getMaxDamage(ItemStack pStack) {
        return DTArmorMaterials.durabilityForType(DTConfigManager.COMMON.cauldronHelmetDurability.get(), Type.HELMET);
    }

    public static float beneficialEffectDurationMultiplier() {
        return DTConfigManager.COMMON.cauldronHelmetBeneficialEffectMultiplier.get().floatValue();
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot pSlot) {
        if (pSlot != EquipmentSlot.HEAD) {
            return super.getDefaultAttributeModifiers(pSlot);
        }

        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();

        builder.put(Attributes.ARMOR, new AttributeModifier(DungeonsTakeover.prefix("cauldron_helmet_armor").toString(), DTConfigManager.COMMON.cauldronHelmetArmor.get(), AttributeModifier.Operation.ADDITION));

        double armorToughness = DTConfigManager.COMMON.cauldronHelmetArmorToughness.get();

        if (armorToughness > 0.0D) {
            builder.put(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(DungeonsTakeover.prefix("cauldron_helmet_armor_toughness").toString(), armorToughness, AttributeModifier.Operation.ADDITION));
        }

        double knockbackResistance = DTConfigManager.COMMON.cauldronHelmetKnockbackResistance.get();

        if (knockbackResistance > 0.0D) {
            builder.put(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(DungeonsTakeover.prefix("cauldron_helmet_knockback_resistance").toString(), knockbackResistance, AttributeModifier.Operation.ADDITION));
        }

        double soulGathering = DTConfigManager.COMMON.cauldronHelmetSoulGathering.get();

        if (soulGathering > 0.0D) {
            builder.put(DTAttributes.SOUL_GATHERING.value(), new AttributeModifier(DungeonsTakeover.prefix("cauldron_helmet").toString(), soulGathering, AttributeModifier.Operation.ADDITION));
        }

        return builder.build();
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
        int durationBonus = Math.round((beneficialEffectDurationMultiplier() - 1.0F) * 100);
        int soulGathering = (int) Math.round(DTConfigManager.COMMON.cauldronHelmetSoulGathering.get());
        List<Component> details = new ArrayList<>();
        details.add(Component.translatable("tooltip.dungeonstakeover.unique.steeping.description", durationBonus).withStyle(ChatFormatting.GRAY));

        if (soulGathering > 0) {
            details.add(Component.translatable("tooltip.dungeonstakeover.artifact.soul_gathering", soulGathering).withStyle(ChatFormatting.AQUA));
        }

        UniqueItem.appendPassive(pTooltipComponents, "tooltip.dungeonstakeover.unique.steeping", Screen.hasShiftDown(), details);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> pConsumer) {
        pConsumer.accept(CauldronHelmetExtensions.INSTANCE);
    }
}

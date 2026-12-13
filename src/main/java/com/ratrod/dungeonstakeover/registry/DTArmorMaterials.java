package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class DTArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIAL = DeferredRegister.create(Registries.ARMOR_MATERIAL, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CAULDRON_HELMET = ARMOR_MATERIAL.register("cauldron_helmet", () -> new ArmorMaterial(
            Map.of(ArmorItem.Type.HELMET, DTConfigManager.COMMON.cauldronHelmetArmor.get()),
            DTConfigManager.COMMON.cauldronHelmetEnchantability.get(),
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            () -> Ingredient.of(ItemStack.EMPTY),
            List.of(new ArmorMaterial.Layer(DungeonsTakeover.prefix("cauldron_helmet"))),
            DTConfigManager.COMMON.cauldronHelmetArmorToughness.get().floatValue(),
            DTConfigManager.COMMON.cauldronHelmetKnockbackResistance.get().floatValue()
    ));



    private static final EnumMap<ArmorItem.Type, Integer> BASE_DURABILITY = Util.make(new EnumMap<>(ArmorItem.Type.class), (armorTypes) -> {
        armorTypes.put(ArmorItem.Type.BOOTS, 13);
        armorTypes.put(ArmorItem.Type.LEGGINGS, 15);
        armorTypes.put(ArmorItem.Type.CHESTPLATE, 16);
        armorTypes.put(ArmorItem.Type.HELMET, 11);
    });

    public static DeferredHolder<ArmorMaterial, ArmorMaterial> template(String name, int durabilityMultiplier, Map<ArmorItem.Type, Integer> protectionFunctionForType, int enchantmentValue, Holder<SoundEvent> sound, float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient) {
        return ARMOR_MATERIAL.register(name, () -> new ArmorMaterial(
                Map.copyOf(protectionFunctionForType),
                enchantmentValue,
                sound,
                repairIngredient,
                List.of(new ArmorMaterial.Layer(DungeonsTakeover.prefix(name))),
                toughness,
                knockbackResistance
        ));
    }

    public static int durabilityForType(int durabilityMultiplier, ArmorItem.Type type) {
        return durabilityMultiplier * BASE_DURABILITY.get(type);
    }
}

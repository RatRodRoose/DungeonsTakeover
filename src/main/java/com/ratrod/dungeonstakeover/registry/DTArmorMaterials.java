package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.Util;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.Map;

public final class DTArmorMaterials {
    private static final EnumMap<ArmorItem.Type, Integer> BASE_DURABILITY = Util.make(new EnumMap<>(ArmorItem.Type.class), (armorTypes) -> {
        armorTypes.put(ArmorItem.Type.BOOTS, 13);
        armorTypes.put(ArmorItem.Type.LEGGINGS, 15);
        armorTypes.put(ArmorItem.Type.CHESTPLATE, 16);
        armorTypes.put(ArmorItem.Type.HELMET, 11);
    });

    public static final ArmorMaterial CAULDRON_HELMET = new ArmorMaterial() {
        @Override
        public int getDurabilityForType(ArmorItem.Type pType) {
            return durabilityForType(33, pType);
        }

        @Override
        public int getDefenseForType(ArmorItem.Type pType) {
            return pType == ArmorItem.Type.HELMET ? 3 : 0;
        }

        @Override
        public int getEnchantmentValue() {
            return 25;
        }

        @Override
        public SoundEvent getEquipSound() {
            return SoundEvents.ARMOR_EQUIP_NETHERITE;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.EMPTY;
        }

        @Override
        public String getName() {
            return DungeonsTakeover.MOD_ID + ":cauldron_helmet";
        }

        @Override
        public float getToughness() {
            return 2.5F;
        }

        @Override
        public float getKnockbackResistance() {
            return 0.0F;
        }
    };

    public static ArmorMaterial template(String name, int durabilityMultiplier, Map<ArmorItem.Type, Integer> protectionFunctionForType, int enchantmentValue, SoundEvent sound, float toughness, float knockbackResistance, Ingredient repairIngredient) {
        return new ArmorMaterial() {
            @Override
            public int getDurabilityForType(ArmorItem.Type pType) {
                return durabilityForType(durabilityMultiplier, pType);
            }

            @Override
            public int getDefenseForType(ArmorItem.Type pType) {
                return protectionFunctionForType.getOrDefault(pType, 0);
            }

            @Override
            public int getEnchantmentValue() {
                return enchantmentValue;
            }

            @Override
            public SoundEvent getEquipSound() {
                return sound;
            }

            @Override
            public Ingredient getRepairIngredient() {
                return repairIngredient;
            }

            @Override
            public String getName() {
                return DungeonsTakeover.MOD_ID + ":" + name;
            }

            @Override
            public float getToughness() {
                return toughness;
            }

            @Override
            public float getKnockbackResistance() {
                return knockbackResistance;
            }
        };
    }

    public static int durabilityForType(int durabilityMultiplier, ArmorItem.Type type) {
        return durabilityMultiplier * BASE_DURABILITY.get(type);
    }

    private DTArmorMaterials() {
    }
}

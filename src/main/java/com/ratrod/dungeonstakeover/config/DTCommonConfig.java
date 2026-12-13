package com.ratrod.dungeonstakeover.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class DTCommonConfig {
    public final ModConfigSpec.IntValue soulHarvesterCooldownTicks;
    public final ModConfigSpec.IntValue soulHarvesterSoulCost;
    public final ModConfigSpec.IntValue soulHarvesterSoulGathering;
    public final ModConfigSpec.DoubleValue soulHarvesterDamage;
    public final ModConfigSpec.DoubleValue soulHarvesterRadius;

    public final ModConfigSpec.IntValue soulHealerCooldownTicks;
    public final ModConfigSpec.IntValue soulHealerSoulCost;
    public final ModConfigSpec.IntValue soulHealerSoulGathering;
    public final ModConfigSpec.DoubleValue soulHealerHealAmount;

    public final ModConfigSpec.IntValue deathcapCooldownTicks;
    public final ModConfigSpec.IntValue deathcapSoulCost;
    public final ModConfigSpec.IntValue deathcapSoulGathering;
    public final ModConfigSpec.IntValue deathcapEffectDurationTicks;
    public final ModConfigSpec.DoubleValue deathcapMushroomizedSpeedBonus;
    public final ModConfigSpec.DoubleValue deathcapMushroomizedAttackSpeedBonus;

    public final ModConfigSpec.DoubleValue soulKnifeAttackDamage;
    public final ModConfigSpec.DoubleValue soulKnifeAttackSpeed;
    public final ModConfigSpec.DoubleValue soulKnifeSoulGathering;

    public final ModConfigSpec.DoubleValue scatterCrossbowArrowDamage;
    public final ModConfigSpec.DoubleValue scatterCrossbowMultiHitDamageMultiplier;

    public final ModConfigSpec.IntValue cauldronHelmetDurability;
    public final ModConfigSpec.IntValue cauldronHelmetArmor;
    public final ModConfigSpec.IntValue cauldronHelmetEnchantability;
    public final ModConfigSpec.DoubleValue cauldronHelmetArmorToughness;
    public final ModConfigSpec.DoubleValue cauldronHelmetKnockbackResistance;
    public final ModConfigSpec.DoubleValue cauldronHelmetBeneficialEffectMultiplier;
    public final ModConfigSpec.DoubleValue cauldronHelmetSoulGathering;

    public final ModConfigSpec.DoubleValue corruptedCauldronMaxHealth;
    public final ModConfigSpec.DoubleValue corruptedCauldronAttackDamage;
    public final ModConfigSpec.DoubleValue corruptedCauldronArmor;
    public final ModConfigSpec.DoubleValue corruptedCauldronFollowRange;
    public final ModConfigSpec.IntValue corruptedCauldronSlimeCount;
    public final ModConfigSpec.IntValue corruptedCauldronBombCount;
    public final ModConfigSpec.IntValue corruptedCauldronMobSummonMin;
    public final ModConfigSpec.IntValue corruptedCauldronMobSummonMax;
    public final ModConfigSpec.DoubleValue corruptedCauldronFireDamage;
    public final ModConfigSpec.IntValue corruptedCauldronFireLifetimeTicks;
    public final ModConfigSpec.DoubleValue corruptedCauldronAcidBombDamage;
    public final ModConfigSpec.DoubleValue corruptedCauldronAcidBombRadius;
    public final ModConfigSpec.BooleanValue corruptedCauldronAcidBombConjuredFire;

    public final ModConfigSpec.DoubleValue conjuredSlimeMaxHealth;
    public final ModConfigSpec.DoubleValue conjuredSlimeAttackDamage;
    public final ModConfigSpec.DoubleValue conjuredSlimeKnockbackResistance;
    public final ModConfigSpec.DoubleValue conjuredSlimeFollowRange;
    public final ModConfigSpec.DoubleValue conjuredSlimeProjectileDamage;
    public final ModConfigSpec.DoubleValue conjuredSlimeProjectileSpeed;

    public final ModConfigSpec.BooleanValue soggySwampEnabled;

    public DTCommonConfig(ModConfigSpec.Builder builder) {
        builder.push("Artifacts");

        builder.push("SoulHarvester");
        soulHarvesterCooldownTicks = builder.defineInRange("Cooldown Ticks", 160, 0, 72000);
        soulHarvesterSoulCost = builder.defineInRange("Soul Cost", 30, 0, 10000);
        soulHarvesterSoulGathering = builder.defineInRange("Soul Gathering", 1, 0, 1000);
        soulHarvesterDamage = builder.defineInRange("Damage", 30.0D, 0.0D, 10000.0D);
        soulHarvesterRadius = builder.defineInRange("Radius", 8.0D, 0.0D, 128.0D);
        builder.pop();

        builder.push("SoulHealer");
        soulHealerCooldownTicks = builder.defineInRange("Cooldown Ticks", 200, 0, 72000);
        soulHealerSoulCost = builder.defineInRange("Soul Cost", 20, 0, 10000);
        soulHealerSoulGathering = builder.defineInRange("Soul Gathering", 1, 0, 1000);
        soulHealerHealAmount = builder.defineInRange("Heal Amount", 10.0D, 0.0D, 10000.0D);
        builder.pop();

        builder.push("DeathcapMushroom");
        deathcapCooldownTicks = builder.defineInRange("Cooldown Ticks", 600, 0, 72000);
        deathcapSoulCost = builder.defineInRange("Soul Cost", 0, 0, 10000);
        deathcapSoulGathering = builder.defineInRange("Soul Gathering", 0, 0, 1000);
        deathcapEffectDurationTicks = builder.comment("Ticks the Mushroomized effect lasts").defineInRange("Effect Duration Ticks", 240, 0, 72000);
        deathcapMushroomizedSpeedBonus = builder.defineInRange("Mushroomized Movement Speed Bonus", 0.2D, 0.0D, 100.0D);
        deathcapMushroomizedAttackSpeedBonus = builder.defineInRange("Mushroomized Attack Speed Bonus", 0.75D, 0.0D, 100.0D);
        builder.pop();

        builder.pop();

        builder.push("Weapons");

        builder.push("SoulKnife");
        soulKnifeAttackDamage = builder.defineInRange("Attack Damage", 3.0D, 0.0D, 10000.0D);
        soulKnifeAttackSpeed = builder.defineInRange("Attack Speed", 2.4D, 0.0D, 10.0D);
        soulKnifeSoulGathering = builder.defineInRange("Soul Gathering", 1.0D, 0.0D, 1000.0D);
        builder.pop();

        builder.push("ScatterCrossbow");
        scatterCrossbowArrowDamage = builder.comment("Base damage per arrow").defineInRange("Arrow Damage", 0.6D, 0.0D, 1000.0D);
        scatterCrossbowMultiHitDamageMultiplier = builder.comment("Damage multiplier applied to every arrow beyond the center one").defineInRange("Multi Hit Damage Multiplier", 0.25D, 0.0D, 1.0D);
        builder.pop();

        builder.pop();

        builder.push("Armor");

        builder.push("CauldronHelmet");
        cauldronHelmetDurability = builder.defineInRange("Durability", 33, 1, 10000);
        cauldronHelmetArmor = builder.defineInRange("Armor", 3, 0, 100);
        cauldronHelmetEnchantability = builder.defineInRange("Enchantability", 25, 0, 100);
        cauldronHelmetArmorToughness = builder.defineInRange("Armor Toughness", 2.5D, 0.0D, 100.0D);
        cauldronHelmetKnockbackResistance = builder.defineInRange("Knockback Resistance", 0.0D, 0.0D, 1.0D);
        cauldronHelmetBeneficialEffectMultiplier = builder.defineInRange("Beneficial Effect Duration Multiplier", 1.25D, 1.0D, 10.0D);
        cauldronHelmetSoulGathering = builder.defineInRange("Soul Gathering", 0.0D, 0.0D, 1000.0D);
        builder.pop();

        builder.pop();

        builder.push("Entities");

        builder.push("CorruptedCauldron");
        corruptedCauldronMaxHealth = builder.defineInRange("Max Health", 500.0D, 1.0D, 100000.0D);
        corruptedCauldronAttackDamage = builder.defineInRange("Attack Damage", 10.0D, 0.0D, 10000.0D);
        corruptedCauldronArmor = builder.defineInRange("Armor", 0.0D, 0.0D, 10000.0D);
        corruptedCauldronFollowRange = builder.defineInRange("Follow Range", 80.0D, 0.0D, 1000.0D);
        corruptedCauldronSlimeCount = builder.comment("Slimes summoned per attack").defineInRange("Slime Count", 12, 0, 256);
        corruptedCauldronBombCount = builder.comment("Bombs dropped per attack").defineInRange("Bomb Count", 5, 0, 256);
        corruptedCauldronMobSummonMin = builder.comment("Minimum orbs summoned per orb summon").defineInRange("Minimum Orb Count", 3, 0, 256);
        corruptedCauldronMobSummonMax = builder.comment("Maximum orbs summoned per orb summon").defineInRange("Maximum Orb Count", 5, 0, 256);
        corruptedCauldronFireDamage = builder.comment("Conjured fire damage dealt on contact").defineInRange("Conjured Fire Damage", 6.0D, 0.0D, 10000.0D);
        corruptedCauldronFireLifetimeTicks = builder.defineInRange("Conjured Fire Lifetime Ticks", 115, 1, 72000);
        corruptedCauldronAcidBombDamage = builder.comment("Acid bomb explosion damage").defineInRange("Acid Bomb Damage", 20.0D, 0.0D, 10000.0D);
        corruptedCauldronAcidBombRadius = builder.comment("Acid bomb explosion radius in blocks").defineInRange("Acid Bomb Radius", 3.5D, 0.0D, 128.0D);
        corruptedCauldronAcidBombConjuredFire = builder.comment("Whether acid bombs leave conjured fire").define("Acid Bomb Conjured Fire", true);
        builder.pop();

        builder.push("ConjuredSlime");
        conjuredSlimeMaxHealth = builder.defineInRange("Health", 10.0D, 1.0D, 100000.0D);
        conjuredSlimeAttackDamage = builder.defineInRange("Attack Damage", 5.0D, 0.0D, 10000.0D);
        conjuredSlimeKnockbackResistance = builder.defineInRange("Knockback Resistance", 0.0D, 0.0D, 1.0D);
        conjuredSlimeFollowRange = builder.defineInRange("Follow Range", 32.0D, 0.0D, 1000.0D);
        conjuredSlimeProjectileDamage = builder.defineInRange("Projectile Damage", 7.0D, 0.0D, 10000.0D);
        conjuredSlimeProjectileSpeed = builder.defineInRange("Projectile Speed", 0.1D, 0.0D, 10.0D);
        builder.pop();

        builder.pop();

        builder.push("Worldgen");

        builder.push("Biomes");
        soggySwampEnabled = builder.comment("Whether the Soggy Swamp biome generates").define("Soggy Swamp", true);
        builder.pop();

        builder.pop();
    }
}
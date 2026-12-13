package com.ratrod.dungeonstakeover.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class DTCommonConfig {
    public final ForgeConfigSpec.IntValue soulHarvesterCooldownTicks;
    public final ForgeConfigSpec.IntValue soulHarvesterSoulCost;
    public final ForgeConfigSpec.IntValue soulHarvesterSoulGathering;
    public final ForgeConfigSpec.DoubleValue soulHarvesterDamage;
    public final ForgeConfigSpec.DoubleValue soulHarvesterRadius;

    public final ForgeConfigSpec.IntValue soulHealerCooldownTicks;
    public final ForgeConfigSpec.IntValue soulHealerSoulCost;
    public final ForgeConfigSpec.IntValue soulHealerSoulGathering;
    public final ForgeConfigSpec.DoubleValue soulHealerHealAmount;

    public final ForgeConfigSpec.IntValue deathcapCooldownTicks;
    public final ForgeConfigSpec.IntValue deathcapSoulCost;
    public final ForgeConfigSpec.IntValue deathcapSoulGathering;
    public final ForgeConfigSpec.IntValue deathcapEffectDurationTicks;
    public final ForgeConfigSpec.DoubleValue deathcapMushroomizedSpeedBonus;
    public final ForgeConfigSpec.DoubleValue deathcapMushroomizedAttackSpeedBonus;

    public final ForgeConfigSpec.DoubleValue soulKnifeAttackDamage;
    public final ForgeConfigSpec.DoubleValue soulKnifeAttackSpeed;
    public final ForgeConfigSpec.DoubleValue soulKnifeSoulGathering;

    public final ForgeConfigSpec.DoubleValue scatterCrossbowArrowDamage;
    public final ForgeConfigSpec.DoubleValue scatterCrossbowArrowPower;
    public final ForgeConfigSpec.DoubleValue scatterCrossbowMultiHitDamageMultiplier;

    public final ForgeConfigSpec.IntValue cauldronHelmetDurability;
    public final ForgeConfigSpec.IntValue cauldronHelmetArmor;
    public final ForgeConfigSpec.IntValue cauldronHelmetEnchantability;
    public final ForgeConfigSpec.DoubleValue cauldronHelmetArmorToughness;
    public final ForgeConfigSpec.DoubleValue cauldronHelmetKnockbackResistance;
    public final ForgeConfigSpec.DoubleValue cauldronHelmetBeneficialEffectMultiplier;
    public final ForgeConfigSpec.DoubleValue cauldronHelmetSoulGathering;

    public final ForgeConfigSpec.DoubleValue corruptedCauldronMaxHealth;
    public final ForgeConfigSpec.DoubleValue corruptedCauldronAttackDamage;
    public final ForgeConfigSpec.DoubleValue corruptedCauldronArmor;
    public final ForgeConfigSpec.DoubleValue corruptedCauldronFollowRange;
    public final ForgeConfigSpec.IntValue corruptedCauldronSlimeCount;
    public final ForgeConfigSpec.IntValue corruptedCauldronBombCount;
    public final ForgeConfigSpec.IntValue corruptedCauldronMobSummonMin;
    public final ForgeConfigSpec.IntValue corruptedCauldronMobSummonMax;
    public final ForgeConfigSpec.DoubleValue corruptedCauldronFireDamage;
    public final ForgeConfigSpec.IntValue corruptedCauldronFireLifetimeTicks;
    public final ForgeConfigSpec.DoubleValue corruptedCauldronAcidBombDamage;
    public final ForgeConfigSpec.DoubleValue corruptedCauldronAcidBombRadius;
    public final ForgeConfigSpec.BooleanValue corruptedCauldronAcidBombConjuredFire;

    public final ForgeConfigSpec.DoubleValue conjuredSlimeMaxHealth;
    public final ForgeConfigSpec.DoubleValue conjuredSlimeAttackDamage;
    public final ForgeConfigSpec.DoubleValue conjuredSlimeKnockbackResistance;
    public final ForgeConfigSpec.DoubleValue conjuredSlimeFollowRange;
    public final ForgeConfigSpec.DoubleValue conjuredSlimeProjectileDamage;
    public final ForgeConfigSpec.DoubleValue conjuredSlimeProjectileSpeed;

    public final ForgeConfigSpec.BooleanValue soggySwampEnabled;

    public DTCommonConfig(ForgeConfigSpec.Builder builder) {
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
        scatterCrossbowArrowPower = builder.comment("Launch power of every arrow").defineInRange("Arrow Power", 3.15D, 0.0D, 100.0D);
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
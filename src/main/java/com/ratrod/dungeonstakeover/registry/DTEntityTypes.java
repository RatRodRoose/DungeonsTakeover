package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.common.entities.misc.ArchIllagerApparition;
import com.ratrod.dungeonstakeover.common.entities.misc.ConjuredFire;
import com.ratrod.dungeonstakeover.common.entities.misc.MobOrbSummon;
import com.ratrod.dungeonstakeover.common.entities.projectile.AcidBomb;
import com.ratrod.dungeonstakeover.common.entities.projectile.ConjuredBall;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTEntityTypes {
    public static final DeferredRegisterTyped<EntityType<?>> ENTITY_TYPE = DeferredRegisterTyped.create(Registries.ENTITY_TYPE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<ConjuredSlime>> CONJURED_SLIME = ENTITY_TYPE.register("conjured_slime", () -> EntityType.Builder.of(ConjuredSlime::new, MobCategory.MONSTER).sized(4.0F, 4.0F).clientTrackingRange(10).build("conjured_slime"));

    public static final DeferredHolder<EntityType<?>, EntityType<ConjuredBall>> CONJURED_BALL = ENTITY_TYPE.register("conjured_ball", () -> EntityType.Builder.<ConjuredBall>of(ConjuredBall::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).build("conjured_ball"));
    public static final DeferredHolder<EntityType<?>, EntityType<ConjuredFire>> CONJURED_FIRE = ENTITY_TYPE.register("conjured_fire", () -> EntityType.Builder.<ConjuredFire>of(ConjuredFire::new, MobCategory.MISC).sized(0.8F, 0.8F).build("conjured_fire"));
    public static final DeferredHolder<EntityType<?>, EntityType<AcidBomb>> ACID_BOMB = ENTITY_TYPE.register("acid_bomb", () -> EntityType.Builder.<AcidBomb>of(AcidBomb::new, MobCategory.MISC).sized(0.5F, 0.5F).build("acid_bomb"));
    public static final DeferredHolder<EntityType<?>, EntityType<MobOrbSummon>> MOB_SUMMON_ORB = ENTITY_TYPE.register("mob_summon_orb", () -> EntityType.Builder.<MobOrbSummon>of(MobOrbSummon::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).build("mob_summon_orb"));
    public static final DeferredHolder<EntityType<?>, EntityType<ArchIllagerApparition>> ARCH_ILLAGER_APPARITION = ENTITY_TYPE.register("arch_illager_apparition", () -> EntityType.Builder.<ArchIllagerApparition>of(ArchIllagerApparition::new, MobCategory.MISC).sized(1.0F, 2.5F).clientTrackingRange(10).build("arch_illager_apparition"));

    public static final DeferredHolder<EntityType<?>, EntityType<CorruptedCauldron>> CORRUPTED_CAULDRON = ENTITY_TYPE.register("corrupted_cauldron", () -> EntityType.Builder.of(CorruptedCauldron::new, MobCategory.MONSTER).fireImmune().sized(2.5F, 2.5F).clientTrackingRange(10).build("corrupted_cauldron"));
}

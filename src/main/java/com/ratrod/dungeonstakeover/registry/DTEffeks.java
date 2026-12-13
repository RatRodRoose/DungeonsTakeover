package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.particles.DTParticleEmitterInfo;

public class DTEffeks {
    public static final DTParticleEmitterInfo CONJURED_BALL_TRAIL = create("conjured_ball_trail");
    public static final DTParticleEmitterInfo CONJURED_BALL_EXPLOSION = create("conjured_ball_explosion");
    public static final DTParticleEmitterInfo ACID_BOMB_TRAIL = create("acid_bomb_trail");
    public static final DTParticleEmitterInfo ACID_BOMB_LAND = create("acid_bomb_land");
    public static final DTParticleEmitterInfo CONJURED_FIRE_EMBERS = create("conjured_fire_embers");
    public static final DTParticleEmitterInfo CAULDRON_RAY = create("cauldron_ray");
    public static final DTParticleEmitterInfo CAULDRON_FIRE_BLAST = create("cauldron_fire_blast");
    public static final DTParticleEmitterInfo CAULDRON_CHARGE = create("cauldron_charge");
    public static final DTParticleEmitterInfo CAULDRON_SMOKE = create("cauldron_smoke");
    public static final DTParticleEmitterInfo ORB_SUMMON = create("orb_summon");
    public static final DTParticleEmitterInfo ORB_SUMMON_CHARGE = create("orb_summon_charge");
    public static final DTParticleEmitterInfo ORB_SUMMON_CIRCLE = create("orb_summon_circle");
    public static final DTParticleEmitterInfo ARCH_ILLAGER_SUMMON_ORB_CHARGE = create("arch_illager_summon_orb_charge");
    public static final DTParticleEmitterInfo ARCH_ILLAGER_SUMMON_ORB_CHARGE_RAYS = create("arch_illager_summon_orb_charge_rays");
    public static final DTParticleEmitterInfo BRAZIER_LIGHTS = create("brazier_lights");
    public static final DTParticleEmitterInfo SOGGY_SWAMP_FOG = create("soggy_swamp_fog");
    public static final DTParticleEmitterInfo SOUL_HARVESTER_EXPLOSION = create("soul_harvester_explosion");
    public static final DTParticleEmitterInfo MUSHROOMIZED_AURA = create("mushroomized_aura");
    public static final DTParticleEmitterInfo SOUL_HEALER_HEAL = create("soul_healer_heal");
    public static final DTParticleEmitterInfo SOUL_HEALER_AURA = create("soul_healer_aura");
    public static final DTParticleEmitterInfo ORB_TRAIL = create("orb_trail");

    private DTEffeks() {}

    public static void register() {}

    private static DTParticleEmitterInfo create(String id) {
        return new DTParticleEmitterInfo(DungeonsTakeover.prefix(id));
    }
}

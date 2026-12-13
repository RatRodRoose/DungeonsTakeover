package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTSoundEvents {
    public static final DeferredRegisterTyped<SoundEvent> SOUND_EVENT = DeferredRegisterTyped.create(BuiltInRegistries.SOUND_EVENT, DungeonsTakeover.MOD_ID);

    // Misc
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_ORB_APPEAR = register("mob_orb_appear");

    // Biome Music
    public static final DeferredHolder<SoundEvent, SoundEvent> SOGGY_SWAMP_MUSIC = register("soggy_swamp_music");

    // Conjured Slime
    public static final DeferredHolder<SoundEvent, SoundEvent> CONJURED_SHOOT = register("conjured_shoot");

    // Arch Illager
    public static final DeferredHolder<SoundEvent, SoundEvent> ARCH_ILLAGER_MIRROR_IN = register("arch_illager_mirror_in");
    public static final DeferredHolder<SoundEvent, SoundEvent> ARCH_ILLAGER_APPEAR_LAUGH = register("arch_illager_appear_laugh");
    public static final DeferredHolder<SoundEvent, SoundEvent> ARCH_ILLAGER_LOAD_SPELL = register("arch_illager_load_spell");
    public static final DeferredHolder<SoundEvent, SoundEvent> ARCH_ILLAGER_SPELL_CAST = register("arch_illager_spell_cast");
    public static final DeferredHolder<SoundEvent, SoundEvent> ARCH_ILLAGER_TAUNT = register("arch_illager_taunt");
    public static final DeferredHolder<SoundEvent, SoundEvent> ARCH_ILLAGER_MIRROR_OUT = register("arch_illager_mirror_out");

    // Corrupted Cauldron
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_IDLE = register("corrupted_cauldron_idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_DEATH = register("corrupted_cauldron_death");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_SPIN_ATTACK = register("corrupted_cauldron_spin_attack");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_HURT = register("corrupted_cauldron_hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_FIRE_BLAST = register("corrupted_cauldron_fire_blast");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_FIRE_CHARGE = register("corrupted_cauldron_fire_charge");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_ATTACK = register("corrupted_cauldron_attack");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_MUSIC_START = register("corrupted_cauldron_music_start");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_MUSIC_LOOP = register("corrupted_cauldron_music_loop");
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTED_CAULDRON_MUSIC_END = register("corrupted_cauldron_music_end");


    // Artifacts
    public static final DeferredHolder<SoundEvent, SoundEvent> SOUL_HARVESTER_EXPLOSION = register("soul_harvester_explosion");
    public static final DeferredHolder<SoundEvent, SoundEvent> SOUL_HARVESTER_VOICE = register("soul_harvester_voice");
    public static final DeferredHolder<SoundEvent, SoundEvent> SOUL_HEALER_USE = register("soul_healer_use");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEATHCAP_MUSHROOM_USE = register("deathcap_mushroom_use");

    public static final DeferredHolder<SoundEvent, SoundEvent> MUSHROOMIZED = register("mushroomized");


    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUND_EVENT.register(name, () -> SoundEvent.createVariableRangeEvent(DungeonsTakeover.prefix(name)));
    }
}

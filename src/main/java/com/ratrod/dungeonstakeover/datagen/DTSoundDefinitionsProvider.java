package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class DTSoundDefinitionsProvider extends SoundDefinitionsProvider {
    public DTSoundDefinitionsProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, DungeonsTakeover.MOD_ID, helper);
    }

    @Override
    public void registerSounds() {
        // Misc
        add(DTSoundEvents.MOB_ORB_APPEAR.getId(), definition().with(sound(DungeonsTakeover.prefix("misc/mob_appear"))));

        // Biome Music
        add(DTSoundEvents.SOGGY_SWAMP_MUSIC.getId(), musicDefinition("biome/soggy_swamp_theme"));

        // Entities

        //Pink Slime
        add(DTSoundEvents.CONJURED_SHOOT.getId(), translatedDefinition("subtitles.entity.conjured_slime.shoot", "Conjured Slime Shoots", "entity/conjured_slime/acid_shoot_", 2));
        // Arch Illager
        add(DTSoundEvents.ARCH_ILLAGER_MIRROR_IN.getId(), singleDefinition("subtitles.entity.arch_illager.mirror_in", "Arch Illager Appears", "entity/arch_illager/boss_summon/mirror_in"));
        add(DTSoundEvents.ARCH_ILLAGER_APPEAR_LAUGH.getId(), singleDefinition("subtitles.entity.arch_illager.appear_laugh", "Arch Illager Laughs", "entity/arch_illager/boss_summon/appear_laugh"));
        add(DTSoundEvents.ARCH_ILLAGER_LOAD_SPELL.getId(), singleDefinition("subtitles.entity.arch_illager.load_spell", "Arch Illager Readies Spell", "entity/arch_illager/boss_summon/load_spell"));
        add(DTSoundEvents.ARCH_ILLAGER_SPELL_CAST.getId(), singleDefinition("subtitles.entity.arch_illager.spell_cast", "Arch Illager Casts Spell", "entity/arch_illager/boss_summon/spell_cast"));
        add(DTSoundEvents.ARCH_ILLAGER_TAUNT.getId(), translatedDefinition("subtitles.entity.arch_illager.taunt", "Arch Illager Taunts", "entity/arch_illager/boss_summon/taunt_", 2));
        add(DTSoundEvents.ARCH_ILLAGER_MIRROR_OUT.getId(), singleDefinition("subtitles.entity.arch_illager.mirror_out", "Arch Illager Vanishes", "entity/arch_illager/boss_summon/mirror_out"));
        // Corrupted Cauldron
        add(DTSoundEvents.CORRUPTED_CAULDRON_IDLE.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.idle", "Corrupted Cauldron Idles", "entity/corrupted_cauldron/idle/idle_", 4));
        add(DTSoundEvents.CORRUPTED_CAULDRON_DEATH.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.death", "Corrupted Cauldron Dies", "entity/corrupted_cauldron/death/cauldron_death_", 1));
        add(DTSoundEvents.CORRUPTED_CAULDRON_SPIN_ATTACK.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.spin_attack", "Corrupted Cauldron Attacks", "entity/corrupted_cauldron/spin_attack/spin_attack_", 3));
        add(DTSoundEvents.CORRUPTED_CAULDRON_HURT.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.hurt", "Corrupted Cauldron Hurts", "entity/corrupted_cauldron/hurt/hurt_", 4));
        add(DTSoundEvents.CORRUPTED_CAULDRON_FIRE_BLAST.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.fire_blast", "Corrupted Cauldron Blasts", "entity/corrupted_cauldron/fire_blast/fire_blast_", 2));
        add(DTSoundEvents.CORRUPTED_CAULDRON_FIRE_CHARGE.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.fire_charge", "Corrupted Cauldron Charges", "entity/corrupted_cauldron/fire_blast/fire_blast_charge_", 1));
        add(DTSoundEvents.CORRUPTED_CAULDRON_ATTACK.getId(), translatedDefinition("subtitles.entity.corrupted_cauldron.attack", "Corrupted Cauldron Attacks", "entity/corrupted_cauldron/attack/attack_", 4));

        add(DTSoundEvents.CORRUPTED_CAULDRON_MUSIC_START.getId(), musicDefinition("entity/corrupted_cauldron/music/cauldron_theme_start"));
        add(DTSoundEvents.CORRUPTED_CAULDRON_MUSIC_LOOP.getId(), musicDefinition("entity/corrupted_cauldron/music/cauldron_theme_loop"));
        add(DTSoundEvents.CORRUPTED_CAULDRON_MUSIC_END.getId(), musicDefinition("entity/corrupted_cauldron/music/cauldron_theme_end"));

        add(DTSoundEvents.SOUL_HARVESTER_EXPLOSION.getId(), singleDefinition("subtitles.item.soul_harvester.explode", "Harvester Unleashes", "artifacts/soul_harvester_explosion"));
        add(DTSoundEvents.SOUL_HARVESTER_VOICE.getId(), singleDefinition("subtitles.item.soul_harvester.voice", "Harvester Souls Wail", "artifacts/soul_harvester_voice"));
        add(DTSoundEvents.SOUL_HEALER_USE.getId(), singleDefinition("subtitles.item.soul_healer.use", "Soul Healer heals", "artifacts/soul_healer_use"));
        add(DTSoundEvents.DEATHCAP_MUSHROOM_USE.getId(), singleDefinition("subtitles.item.deathcap_mushroom.use", "Ate Deathcap Mushroom", "artifacts/deathcap_shroom_eat"));

        add(DTSoundEvents.MUSHROOMIZED.getId(), singleDefinition("subtitles.mob_effect.mushroomized", "Mushroomized", "mob_effect/mushroomized"));


    }

    public static SoundDefinition musicDefinition(String soundPath) {
        return definition().with(sound(DungeonsTakeover.prefix(soundPath)));
    }

    public static SoundDefinition translatedDefinition(String unlocalisedSubtitle, String localisedSubtitle, String soundPath, int variants) {
        DTLanguageProvider.addManualTranslation(unlocalisedSubtitle, localisedSubtitle);
        SoundDefinition definition = definition().subtitle(unlocalisedSubtitle);

        for (int variant = 1; variant <= variants; variant++) {
            definition = definition.with(sound(DungeonsTakeover.prefix(soundPath + variant)));
        }

        return definition;
    }

    public static SoundDefinition singleDefinition(String unlocalisedSubtitle, String localisedSubtitle, String soundPath) {
        DTLanguageProvider.addManualTranslation(unlocalisedSubtitle, localisedSubtitle);
        return definition().subtitle(unlocalisedSubtitle).with(sound(DungeonsTakeover.prefix(soundPath)));
    }
}

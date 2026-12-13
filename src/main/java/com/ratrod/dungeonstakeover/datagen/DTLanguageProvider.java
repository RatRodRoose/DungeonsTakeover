package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;
import net.nikdo53.neobackports.registry.DeferredHolder;
import org.apache.commons.lang3.text.WordUtils;

public class DTLanguageProvider extends LanguageProvider {
    private static final Object2ObjectOpenHashMap<String, String> MANUAL_TRANSLATIONS = new Object2ObjectOpenHashMap<String, String>();

    public DTLanguageProvider(PackOutput output, String locale) {
        super(output, DungeonsTakeover.MOD_ID, locale);
    }

    public static void addManualTranslation(String localisedKey, String translationValue) {
        MANUAL_TRANSLATIONS.put(localisedKey, translationValue);
    }

    @Override
    protected void addTranslations() {
        this.add("biome.dungeonstakeover.soggy_swamp", "Soggy Swamp");

        this.add("advancements.dungeonstakeover.arch_illagers_reign.title", "Arch Illager's Reign");
        this.add("advancements.dungeonstakeover.arch_illagers_reign.description", "The Arch Illager has taken control of the Overworld, it is up you to stop this");
        this.add("advancements.dungeonstakeover.weapons_and_artifacts.title", "Weapons & Artifacts");
        this.add("advancements.dungeonstakeover.weapons_and_artifacts.description", "Discover powerful weapons and artifacts");
        this.add("advancements.dungeonstakeover.kill_corrupted_cauldron.title", "Bad Pot");
        this.add("advancements.dungeonstakeover.kill_corrupted_cauldron.description", "Defeat the Corrupted Cauldron");
        this.add("advancements.dungeonstakeover.obtain_soul_harvester.title", "A box or a book?");
        this.add("advancements.dungeonstakeover.obtain_soul_harvester.description", "Obtain a Soul Harvester");


        this.add("creativetab.dungeonstakeover.blocks", "Dungeons Takeover: Blocks");
        this.add("creativetab.dungeonstakeover.items", "Dungeons Takeover: Items");
        this.add("creativetab.dungeonstakeover.entities", "Dungeons Takeover: Entities");

        this.add("tooltip.dungeonstakeover.artifact.cooldown", "Cooldown: %s");
        this.add("tooltip.dungeonstakeover.artifact.soul_cost", "Cost: %s Souls");

        this.add("tooltip.dungeonstakeover.artifact.description_hint", "Hold Shift to show description");
        this.add("tooltip.dungeonstakeover.artifact.soul_harvester.description", "Harness souls and unleash them in a soul explosion");
        this.add("tooltip.dungeonstakeover.artifact.deathcap_mushroom.description", "Grants the Mushroomized effect giving a burst of movement and attack speed");
        this.add("tooltip.dungeonstakeover.artifact.soul_healer.description", "Use the power of souls to heal yourself for 10 health");

        this.add("tooltip.dungeonstakeover.artifact.soul_gathering", "+%s Soul Gathering");
        this.add("tooltip.dungeonstakeover.unique", "Unique");
        this.add("tooltip.dungeonstakeover.unique.steeping", "Steeping");
        this.add("tooltip.dungeonstakeover.unique.steeping.description", "Increases beneficial effect duration by %s%%");
        this.add("tooltip.dungeonstakeover.shift_hint", "[Hold Shift]");
        this.add("attribute.name.soul_gathering", "Soul Gathering");
        this.add("effect.dungeonstakeover.mushroomized", "Mushroomized");

        this.add("gui.dungeonstakeover.artifact_slots.toggle", "Artifacts");
        this.add("screen.dungeonstakeover.artifacts", "Artifacts");
        this.add("screen.dungeonstakeover.boss_summoner", "Boss Summoner");
        this.add("gui.dungeonstakeover.boss_summoner.mob_id", "Mob");
        this.add("gui.dungeonstakeover.boss_summoner.arch_illager", "Arch Illager:");
        this.add("gui.dungeonstakeover.boss_summoner.invalid_mob_id", "Unknown mob id");
        this.add("gui.dungeonstakeover.boss_summoner.entity_nbt", "NBT (Optional)");
        this.add("gui.dungeonstakeover.boss_summoner.invalid_nbt", "Invalid NBT");
        this.add("screen.dungeonstakeover.mob_summoner", "Mob Summoner");
        this.add("gui.dungeonstakeover.mob_summoner.mob_id", "Mob");
        this.add("gui.dungeonstakeover.mob_summoner.invalid_mob_id", "Unknown mob id");
        this.add("gui.dungeonstakeover.mob_summoner.entity_nbt", "NBT (Optional)");
        this.add("gui.dungeonstakeover.mob_summoner.invalid_nbt", "Invalid NBT");
        this.add("key.categories.dungeonstakeover", "Dungeons Takeover");
        this.add("key.dungeonstakeover.artifact_menu", "Artifact Menu");
        this.add("message.dungeonstakeover.boss_area.protected", "Mysterious power is preventing you from doing this.");

        for (DeferredHolder<Item, ? extends Item> item : DTItems.ITEM.getEntries()) {
            if (!(item.value() instanceof BlockItem) && !(item.value() instanceof SmithingTemplateItem)) {
                this.addItem(item::value, WordUtils.capitalize(item.getId().getPath().replace("_", " ")));
            }
        }
        for (DeferredHolder<Block, ? extends Block> block : DTBlocks.BLOCK.getEntries()) {
            this.addBlock(block::value, WordUtils.capitalize(block.getId().getPath().replace("_", " ")));
        }

        for (DeferredHolder<EntityType<?>, ? extends EntityType<?>> en : DTEntityTypes.ENTITY_TYPE.getEntries()) {
            this.addEntityType(en::value, WordUtils.capitalize(en.getId().getPath().replace("_", " ")));
        }


        MANUAL_TRANSLATIONS.forEach(this::add);
    }
}

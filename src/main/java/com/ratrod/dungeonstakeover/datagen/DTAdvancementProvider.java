package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class DTAdvancementProvider extends AdvancementProvider {

    public DTAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new DTAdvancements()));
    }

    public static class DTAdvancements implements AdvancementGenerator {

        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper) {
            AdvancementHolder archIllagersReign = Advancement.Builder.advancement()
                    .display(DTBlocks.BOSS_SUMMONER.get(), title("arch_illagers_reign"), description("arch_illagers_reign"), DungeonsTakeover.prefix("textures/block/soggy_dirt.png"), AdvancementType.TASK, false, false, false)
                    .addCriterion("joined_world", PlayerTrigger.TriggerInstance.tick())
                    .save(saver, DungeonsTakeover.prefix("arch_illagers_reign"), existingFileHelper);

            AdvancementHolder weaponsAndArtifacts = Advancement.Builder.advancement()
                    .display(DTItems.SOUL_KNIFE.get(), title("weapons_and_artifacts"), description("weapons_and_artifacts"), DungeonsTakeover.prefix("textures/block/old_stone_bricks.png"), AdvancementType.TASK, false, false, false)
                    .addCriterion("joined_world", PlayerTrigger.TriggerInstance.tick())
                    .save(saver, DungeonsTakeover.prefix("weapons_and_artifacts"), existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(archIllagersReign)
                    .display(DTItems.CAULDRON_HELMET.get(), title("kill_corrupted_cauldron"), description("kill_corrupted_cauldron"), null, AdvancementType.CHALLENGE, true, true, false)
                    .addCriterion("kill_corrupted_cauldron", KilledTrigger.TriggerInstance.playerKilledEntity(EntityPredicate.Builder.entity().of(DTEntityTypes.CORRUPTED_CAULDRON.get())))
                    .save(saver, DungeonsTakeover.prefix("kill_corrupted_cauldron"), existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(weaponsAndArtifacts)
                    .display(DTItems.SOUL_HARVESTER.get(), title("obtain_soul_harvester"), description("obtain_soul_harvester"), null, AdvancementType.TASK, true, true, false)
                    .addCriterion("obtain_soul_harvester", InventoryChangeTrigger.TriggerInstance.hasItems(DTItems.SOUL_HARVESTER.get()))
                    .save(saver, DungeonsTakeover.prefix("obtain_soul_harvester"), existingFileHelper);
        }

        private static Component title(String pName) {
            return Component.translatable("advancements." + DungeonsTakeover.MOD_ID + "." + pName + ".title");
        }

        private static Component description(String pName) {
            return Component.translatable("advancements." + DungeonsTakeover.MOD_ID + "." + pName + ".description");
        }
    }
}

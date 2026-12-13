package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = DungeonsTakeover.MOD_ID)
public class DTDataGenerators {
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper efh = event.getExistingFileHelper();

        DTTagProvider.BlocksProvider blockTagsProvider = new DTTagProvider.BlocksProvider(packOutput, lookupProvider, efh);
        generator.addProvider(true, blockTagsProvider);
        generator.addProvider(true, new DTTagProvider.ItemsProvider(packOutput, lookupProvider, blockTagsProvider, efh));
        generator.addProvider(true, new DTTagProvider.EntityTypesProvider(packOutput, lookupProvider, efh));
        generator.addProvider(true, new DTItemModelProvider(packOutput, efh));
        generator.addProvider(true, new DTSoundDefinitionsProvider(packOutput, efh));
        generator.addProvider(true, new DTLanguageProvider(packOutput, "en_us"));
        generator.addProvider(true, new DTRecipeProvider(packOutput, lookupProvider));
        generator.addProvider(true, new DTParticleDescriptionProvider(packOutput, efh));
        generator.addProvider(true, new DTLootTableProvider(packOutput, lookupProvider));
        generator.addProvider(true, new DTBlockStateProvider(packOutput, efh));
        generator.addProvider(true, new DTLootModifierProvider(packOutput, lookupProvider));
        generator.addProvider(true, new DTAdvancementProvider(packOutput, lookupProvider, efh));
        DTDatapackBuiltinEntriesProvider datapackProvider = new DTDatapackBuiltinEntriesProvider(packOutput, lookupProvider);
        generator.addProvider(true, datapackProvider);
        generator.addProvider(true, new DTTagProvider.BiomesProvider(packOutput, datapackProvider.getRegistryProvider(), efh));
    }
}

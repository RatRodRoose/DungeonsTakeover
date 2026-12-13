package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

import java.util.function.Predicate;

public class DTCreativeModeTabs {
    public static final DeferredRegisterTyped<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegisterTyped.create(Registries.CREATIVE_MODE_TAB, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DT_BLOCKS = CREATIVE_MODE_TAB.register("dt_blocks",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(DTBlocks.SOGGY_GRASS_BLOCK.value()))
                    .title(Component.translatable("creativetab.dungeonstakeover.blocks"))
                    .withTabsBefore(CreativeModeTabs.BUILDING_BLOCKS)
                    .displayItems((pParameters, pOutput) -> addItems(pOutput, item -> item instanceof BlockItem))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DT_ITEMS = CREATIVE_MODE_TAB.register("dt_items",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(DTItems.SOUL_HARVESTER.value()))
                    .title(Component.translatable("creativetab.dungeonstakeover.items"))
                    .withTabsBefore(DT_BLOCKS.getKey())
                    .displayItems((pParameters, pOutput) -> addItems(pOutput, item -> !(item instanceof BlockItem) && !(item instanceof SpawnEggItem) && !(item == DTItems.CONJURED_SLIME_BALL.value())))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DT_ENTITIES = CREATIVE_MODE_TAB.register("dt_entities",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(DTItems.CONJURED_SLIME_SPAWN_EGG.value()))
                    .title(Component.translatable("creativetab.dungeonstakeover.entities"))
                    .withTabsBefore(DT_ITEMS.getKey())
                    .displayItems((pParameters, pOutput) -> addItems(pOutput, item -> item instanceof SpawnEggItem))
                    .build());

    private static void addItems(CreativeModeTab.Output pOutput, Predicate<Item> pFilter) {
        DTItems.ITEM.getEntries().stream()
                .map(DeferredHolder::get)
                .filter(pFilter)
                .forEach(pOutput::accept);
    }
}

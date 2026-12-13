package com.ratrod.dungeonstakeover.datagen.loot;

import com.ratrod.dungeonstakeover.datagen.DTLootTableProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;

import java.util.Set;
import java.util.stream.Collectors;

public class DTBlockLootTables extends BlockLootSubProvider {
    private final Holder<Enchantment> fortune;

    public DTBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        this.fortune = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
    }

    @Override
    public void generate() {
        this.dropSelf(DTBlocks.OLD_STONE_BRICKS.get());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICKS.get());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICKS.get());

        this.dropSelf(DTBlocks.OLD_STONE_BRICK_STAIRS.get());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICK_STAIRS.get());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.get());

        this.dropSelf(DTBlocks.OLD_STONE_BRICK_SLAB.get());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICK_SLAB.get());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICK_SLAB.get());

        this.dropSelf(DTBlocks.OLD_STONE_BRICK_WALL.get());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICK_WALL.get());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICK_WALL.get());

        this.dropSelf(DTBlocks.SOGGY_GRASS_BLOCK.get());
        this.dropSelf(DTBlocks.SOGGY_DIRT_BLOCK.get());
        this.dropSelf(DTBlocks.MUSCARIA.get());
        this.dropSelf(DTBlocks.LARGE_MUSCARIA.get());
        this.add(DTBlocks.LILY_LITTER.get(), block -> createSilkTouchOrShearsDispatchTable(DTBlocks.LILY_LITTER.get(), AlternativesEntry.alternatives(EmptyLootItem.emptyItem())));

        this.dropSelf(DTBlocks.TEMPLE_BRAZIER.get());
        this.dropSelf(DTBlocks.DEATH_SIGN.get());
        this.dropSelf(DTBlocks.BOSS_SUMMONER.get());
        this.dropSelf(DTBlocks.MOB_SUMMONER.get());
        this.add(DTBlocks.REED_PLANES.get(), block -> createSilkTouchOrShearsDispatchTable(DTBlocks.REED_PLANES.get(), AlternativesEntry.alternatives(EmptyLootItem.emptyItem())));
        this.add(DTBlocks.SOGGY_FIDDLEHEAD.get(), block -> createSilkTouchOrShearsDispatchTable(DTBlocks.SOGGY_FIDDLEHEAD.get(), AlternativesEntry.alternatives(EmptyLootItem.emptyItem())));

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        Set<Block> excluded = Set.of(

        );

        return DTLootTableProvider.knownSet(BuiltInRegistries.BLOCK).stream()
                .filter(block -> !excluded.contains(block))
                .collect(Collectors.toSet());
    }
}

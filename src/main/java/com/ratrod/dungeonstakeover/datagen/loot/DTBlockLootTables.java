package com.ratrod.dungeonstakeover.datagen.loot;

import com.ratrod.dungeonstakeover.datagen.DTLootTableProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;

import java.util.Set;
import java.util.stream.Collectors;

public class DTBlockLootTables extends BlockLootSubProvider {

    public DTBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    public void generate() {
        this.dropSelf(DTBlocks.OLD_STONE_BRICKS.value());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICKS.value());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICKS.value());

        this.dropSelf(DTBlocks.OLD_STONE_BRICK_STAIRS.value());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICK_STAIRS.value());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.value());

        this.dropSelf(DTBlocks.OLD_STONE_BRICK_SLAB.value());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICK_SLAB.value());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICK_SLAB.value());

        this.dropSelf(DTBlocks.OLD_STONE_BRICK_WALL.value());
        this.dropSelf(DTBlocks.DECAYED_STONE_BRICK_WALL.value());
        this.dropSelf(DTBlocks.OVERGROWN_STONE_BRICK_WALL.value());

        this.dropSelf(DTBlocks.SOGGY_GRASS_BLOCK.value());
        this.dropSelf(DTBlocks.SOGGY_DIRT_BLOCK.value());
        this.dropSelf(DTBlocks.MUSCARIA.value());
        this.dropSelf(DTBlocks.LARGE_MUSCARIA.value());
        this.add(DTBlocks.LILY_LITTER.value(), block -> createSilkTouchOrShearsDispatchTable(DTBlocks.LILY_LITTER.value(), AlternativesEntry.alternatives(EmptyLootItem.emptyItem())));

        this.dropSelf(DTBlocks.TEMPLE_BRAZIER.value());
        this.dropSelf(DTBlocks.DEATH_SIGN.value());
        this.dropSelf(DTBlocks.BOSS_SUMMONER.value());
        this.dropSelf(DTBlocks.MOB_SUMMONER.value());
        this.add(DTBlocks.REED_PLANES.value(), block -> createSilkTouchOrShearsDispatchTable(DTBlocks.REED_PLANES.value(), AlternativesEntry.alternatives(EmptyLootItem.emptyItem())));
        this.add(DTBlocks.SOGGY_FIDDLEHEAD.value(), block -> createSilkTouchOrShearsDispatchTable(DTBlocks.SOGGY_FIDDLEHEAD.value(), AlternativesEntry.alternatives(EmptyLootItem.emptyItem())));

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

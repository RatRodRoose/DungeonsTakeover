package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.datagen.parent.ExpandedItemModelProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class DTItemModelProvider extends ExpandedItemModelProvider {
    public DTItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        super.registerModels();

        basicItem(DTItems.CONJURED_SLIME_BALL.get());
        basicItem(DTItems.CAULDRON_HELMET.get(), DungeonsTakeover.prefix("item/cauldron_helmet_item"));
        handheldItem(DTItems.SOUL_KNIFE.get(), DungeonsTakeover.prefix("item/soul_knife"));
        blockBasicItem(DTBlocks.SOGGY_FIDDLEHEAD.get(), DungeonsTakeover.prefix("block/soggy_fiddlehead"));
        blockBasicItem(DTBlocks.LILY_LITTER.get(), DungeonsTakeover.prefix("item/lily_litter"));

        withExistingParent("conjured_slime_spawn_egg", mcLoc("item/template_spawn_egg"));
        withExistingParent("corrupted_cauldron_spawn_egg", mcLoc("item/template_spawn_egg"));

        block(DTBlocks.OLD_STONE_BRICKS.get());
        block(DTBlocks.DECAYED_STONE_BRICKS.get());
        block(DTBlocks.OVERGROWN_STONE_BRICKS.get());

        block(DTBlocks.OLD_STONE_BRICK_STAIRS.get());
        block(DTBlocks.DECAYED_STONE_BRICK_STAIRS.get());
        block(DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.get());

        block(DTBlocks.OLD_STONE_BRICK_SLAB.get());
        block(DTBlocks.DECAYED_STONE_BRICK_SLAB.get());
        block(DTBlocks.OVERGROWN_STONE_BRICK_SLAB.get());

        wallInventory(DTBlocks.OLD_STONE_BRICK_WALL.get());
        wallInventory(DTBlocks.DECAYED_STONE_BRICK_WALL.get());
        wallInventory(DTBlocks.OVERGROWN_STONE_BRICK_WALL.get());

        block(DTBlocks.SOGGY_GRASS_BLOCK.get());
        block(DTBlocks.SOGGY_DIRT_BLOCK.get());

        blockBasicItem(DTBlocks.REED_PLANES.get(), DungeonsTakeover.prefix("block/reed_planes_top"));

        block(DTBlocks.TEMPLE_BRAZIER.get());
        block(DTBlocks.DEATH_SIGN.get());
        block(DTBlocks.MUSCARIA.get());
        block(DTBlocks.LARGE_MUSCARIA.get());
        blockBasicItem(DTBlocks.BOSS_SUMMONER.get(), DungeonsTakeover.prefix("block/boss_summoner"));
        blockBasicItem(DTBlocks.MOB_SUMMONER.get(), DungeonsTakeover.prefix("block/mob_summoner"));

    }
}

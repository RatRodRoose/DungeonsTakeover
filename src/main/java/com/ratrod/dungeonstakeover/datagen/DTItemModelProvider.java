package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.datagen.parent.ExpandedItemModelProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;

public class DTItemModelProvider extends ExpandedItemModelProvider {
    public DTItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        super.registerModels();

        basicItem(DTItems.CONJURED_SLIME_BALL.value());
        basicItem(DTItems.CAULDRON_HELMET.value(), DungeonsTakeover.prefix("item/cauldron_helmet_item"));
        handheldItem(DTItems.SOUL_KNIFE.value(), DungeonsTakeover.prefix("item/soul_knife"));
        blockBasicItem(DTBlocks.SOGGY_FIDDLEHEAD.value(), DungeonsTakeover.prefix("block/soggy_fiddlehead"));
        blockBasicItem(DTBlocks.LILY_LITTER.value(), DungeonsTakeover.prefix("item/lily_litter"));

        withExistingParent("conjured_slime_spawn_egg", mcLoc("item/template_spawn_egg"));
        withExistingParent("corrupted_cauldron_spawn_egg", mcLoc("item/template_spawn_egg"));

        block(DTBlocks.OLD_STONE_BRICKS.value());
        block(DTBlocks.DECAYED_STONE_BRICKS.value());
        block(DTBlocks.OVERGROWN_STONE_BRICKS.value());

        block(DTBlocks.OLD_STONE_BRICK_STAIRS.value());
        block(DTBlocks.DECAYED_STONE_BRICK_STAIRS.value());
        block(DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.value());

        block(DTBlocks.OLD_STONE_BRICK_SLAB.value());
        block(DTBlocks.DECAYED_STONE_BRICK_SLAB.value());
        block(DTBlocks.OVERGROWN_STONE_BRICK_SLAB.value());

        wallInventory(DTBlocks.OLD_STONE_BRICK_WALL.value());
        wallInventory(DTBlocks.DECAYED_STONE_BRICK_WALL.value());
        wallInventory(DTBlocks.OVERGROWN_STONE_BRICK_WALL.value());

        block(DTBlocks.SOGGY_GRASS_BLOCK.value());
        block(DTBlocks.SOGGY_DIRT_BLOCK.value());

        blockBasicItem(DTBlocks.REED_PLANES.value(), DungeonsTakeover.prefix("block/reed_planes_top"));

        block(DTBlocks.TEMPLE_BRAZIER.value());
        block(DTBlocks.DEATH_SIGN.value());
        block(DTBlocks.MUSCARIA.value());
        block(DTBlocks.LARGE_MUSCARIA.value());
        blockBasicItem(DTBlocks.BOSS_SUMMONER.value(), DungeonsTakeover.prefix("block/boss_summoner"));
        blockBasicItem(DTBlocks.MOB_SUMMONER.value(), DungeonsTakeover.prefix("block/mob_summoner"));

    }
}

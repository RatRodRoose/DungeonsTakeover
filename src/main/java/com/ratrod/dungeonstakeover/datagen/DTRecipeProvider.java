package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.datagen.parent.ExpandedRecipeProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class DTRecipeProvider extends ExpandedRecipeProvider {
    public DTRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pWriter) {
        super.buildRecipes(pWriter);

        stoneSet(pWriter, DTBlocks.OLD_STONE_BRICKS.get(), DTBlocks.OLD_STONE_BRICK_STAIRS.get(), DTBlocks.OLD_STONE_BRICK_SLAB.get(), DTBlocks.OLD_STONE_BRICK_WALL.get());
        stoneSet(pWriter, DTBlocks.DECAYED_STONE_BRICKS.get(), DTBlocks.DECAYED_STONE_BRICK_STAIRS.get(), DTBlocks.DECAYED_STONE_BRICK_SLAB.get(), DTBlocks.DECAYED_STONE_BRICK_WALL.get());
        stoneSet(pWriter, DTBlocks.OVERGROWN_STONE_BRICKS.get(), DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.get(), DTBlocks.OVERGROWN_STONE_BRICK_SLAB.get(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.get());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DTBlocks.OLD_STONE_BRICKS.get())
                .requires(Blocks.CRACKED_STONE_BRICKS)
                .requires(Items.GLOW_LICHEN)
                .unlockedBy(getHasName(Blocks.CRACKED_STONE_BRICKS), has(Blocks.CRACKED_STONE_BRICKS))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DTBlocks.DECAYED_STONE_BRICKS.get())
                .requires(Blocks.CRACKED_STONE_BRICKS)
                .requires(Items.GLOW_LICHEN, 2)
                .unlockedBy(getHasName(Blocks.CRACKED_STONE_BRICKS), has(Blocks.CRACKED_STONE_BRICKS))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DTBlocks.OVERGROWN_STONE_BRICKS.get())
                .requires(Blocks.CRACKED_STONE_BRICKS)
                .requires(Items.GLOW_LICHEN, 3)
                .unlockedBy(getHasName(Blocks.CRACKED_STONE_BRICKS), has(Blocks.CRACKED_STONE_BRICKS))
                .save(pWriter);
    }
}

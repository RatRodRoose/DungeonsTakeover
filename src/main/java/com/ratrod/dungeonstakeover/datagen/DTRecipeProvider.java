package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.datagen.parent.ExpandedRecipeProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Consumer;

public class DTRecipeProvider extends ExpandedRecipeProvider {
    public DTRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        super.buildRecipes(pWriter);

        stoneSet(pWriter, DTBlocks.OLD_STONE_BRICKS.value(), DTBlocks.OLD_STONE_BRICK_STAIRS.value(), DTBlocks.OLD_STONE_BRICK_SLAB.value(), DTBlocks.OLD_STONE_BRICK_WALL.value());
        stoneSet(pWriter, DTBlocks.DECAYED_STONE_BRICKS.value(), DTBlocks.DECAYED_STONE_BRICK_STAIRS.value(), DTBlocks.DECAYED_STONE_BRICK_SLAB.value(), DTBlocks.DECAYED_STONE_BRICK_WALL.value());
        stoneSet(pWriter, DTBlocks.OVERGROWN_STONE_BRICKS.value(), DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.value(), DTBlocks.OVERGROWN_STONE_BRICK_SLAB.value(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.value());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DTBlocks.OLD_STONE_BRICKS.value())
                .requires(Blocks.CRACKED_STONE_BRICKS)
                .requires(Items.GLOW_LICHEN)
                .unlockedBy(getHasName(Blocks.CRACKED_STONE_BRICKS), has(Blocks.CRACKED_STONE_BRICKS))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DTBlocks.DECAYED_STONE_BRICKS.value())
                .requires(Blocks.CRACKED_STONE_BRICKS)
                .requires(Items.GLOW_LICHEN, 2)
                .unlockedBy(getHasName(Blocks.CRACKED_STONE_BRICKS), has(Blocks.CRACKED_STONE_BRICKS))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DTBlocks.OVERGROWN_STONE_BRICKS.value())
                .requires(Blocks.CRACKED_STONE_BRICKS)
                .requires(Items.GLOW_LICHEN, 3)
                .unlockedBy(getHasName(Blocks.CRACKED_STONE_BRICKS), has(Blocks.CRACKED_STONE_BRICKS))
                .save(pWriter);
    }
}

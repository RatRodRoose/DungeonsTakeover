package com.ratrod.dungeonstakeover.datagen.parent;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

public class ExpandedRecipeProvider extends RecipeProvider {
    public ExpandedRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {

    }

    protected static void stoneSet(Consumer<FinishedRecipe> pWriter, ItemLike block, ItemLike stairs, ItemLike slab, ItemLike wall) {
        String stairsName = path(stairs);
        String slabName = path(slab);
        String wallName = path(wall);


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                .define('#', block)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .unlockedBy(getHasName(block), has(block))
                .save(pWriter, DungeonsTakeover.prefix(stairsName));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, slab, 6)
                .define('#', block)
                .pattern("###")
                .unlockedBy(getHasName(block), has(block))
                .save(pWriter, DungeonsTakeover.prefix(slabName));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, wall, 6)
                .define('#', block)
                .pattern("###").pattern("###")
                .unlockedBy(getHasName(block), has(block))
                .save(pWriter, DungeonsTakeover.prefix(wallName));

        stonecutterResultFromBase(pWriter, RecipeCategory.BUILDING_BLOCKS, stairs, block);
        stonecutterResultFromBase(pWriter, RecipeCategory.BUILDING_BLOCKS, slab, block);
        stonecutterResultFromBase(pWriter, RecipeCategory.BUILDING_BLOCKS, wall, block);
    }

    protected static void ender(Consumer<FinishedRecipe> pWriter, ItemLike base, ItemLike result) {
        String resultName = path(result);


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, 4)
                .define('#', base)
                .define('p', Items.ENDER_PEARL)

                .pattern(" # ")
                .pattern("#p#")
                .pattern(" # ")
                .unlockedBy(getHasName(base), has(base))
                .save(pWriter, DungeonsTakeover.prefix(resultName));
    }



    protected static void woodSet(Consumer<FinishedRecipe> pWriter, ItemLike planks, ItemLike stairs, ItemLike slab, ItemLike fence, ItemLike fenceGate, ItemLike button, ItemLike pressurePlate, ItemLike log, ItemLike woodBlock) {
        String planksName = path(planks);

        if (log != null) {
            String woodName = planksName.replace("planks", "wood");

            ItemLike wood = woodBlock != null ? woodBlock : BuiltInRegistries.BLOCK.get(DungeonsTakeover.prefix(woodName)).asItem();

            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, wood, 3)
                    .define('#', log)
                    .pattern("##")
                    .pattern("##")
                    .unlockedBy(getHasName(log), has(log))
                    .save(pWriter, DungeonsTakeover.prefix(woodName));

            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, planks, 4)
                    .requires(log)
                    .unlockedBy(getHasName(log), has(log))
                    .save(pWriter, DungeonsTakeover.prefix(planksName));

            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, planks, 4)
                    .requires(wood)
                    .unlockedBy(getHasName(wood), has(wood))
                    .save(pWriter, DungeonsTakeover.prefix(planksName + "_from_wood"));
        }

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                .define('#', planks)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, DungeonsTakeover.prefix(path(stairs)));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, slab, 6)
                .define('#', planks)
                .pattern("###")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, DungeonsTakeover.prefix(path(slab)));

        if (fence != null) {
            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, fence, 3)
                    .define('#', planks)
                    .define('s', Items.STICK)
                    .pattern("#s#")
                    .pattern("#s#")
                    .unlockedBy(getHasName(planks), has(planks))
                    .save(pWriter, DungeonsTakeover.prefix(path(fence)));
        }

        if (fenceGate != null) {
            ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, fenceGate)
                    .define('#', planks)
                    .define('s', Items.STICK)
                    .pattern("s#s")
                    .pattern("s#s")
                    .unlockedBy(getHasName(planks), has(planks))
                    .save(pWriter, DungeonsTakeover.prefix(path(fenceGate)));
        }


        if (button != null) {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, button)
                    .requires(planks)
                    .unlockedBy(getHasName(planks), has(planks))
                    .save(pWriter, DungeonsTakeover.prefix(path(button)));
        }

        if (pressurePlate != null) {
            ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, pressurePlate)
                    .define('#', planks)
                    .pattern("##")
                    .unlockedBy(getHasName(planks), has(planks))
                    .save(pWriter, DungeonsTakeover.prefix(path(pressurePlate)));
        }
    }

    private static String path(ItemLike item) {
        return BuiltInRegistries.ITEM.getKey(item.asItem()).getPath();
    }

}

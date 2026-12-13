package com.ratrod.dungeonstakeover.datagen.parent;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ExpandedBlockStateProvider extends BlockStateProvider {
    public ExpandedBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, DungeonsTakeover.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

    }

    public void wallBlockWithInventory(WallBlock block, String texture) {
        wallBlock(block, DungeonsTakeover.prefix("block/" + texture));
        models().wallInventory(name(block) + "_inventory", DungeonsTakeover.prefix("block/" + texture));

    }

    public void stoneBrickSet(Block base, StairBlock stairs, SlabBlock slab, WallBlock wall) {
        String baseName = name(base);
        ResourceLocation texture = DungeonsTakeover.prefix("block/" + baseName);

        simpleBlock(base);
        stairsBlock(stairs, texture);
        slabBlock(slab, texture, texture);
        wallBlockWithInventory(wall, baseName);
    }

    public void cubeBottomTopSide(Block block, ResourceLocation bottom) {
        simpleBlock(block, models().cubeBottomTop(name(block), DungeonsTakeover.prefix("block/" + name(block) + "_side"), bottom, DungeonsTakeover.prefix("block/" + name(block) + "_top")));
    }

    public void simpleBlockAlt(Block block, ResourceLocation texture) {
        simpleBlock(block, cubeAllAlt(block, texture));
    }

    public void leavesBlock(Block block, ResourceLocation texture) {
        simpleBlock(block, models()
                .withExistingParent(name(block), mcLoc("block/leaves"))
                .texture("all", texture));
    }

    public void cubeBottomTop(Block block, ResourceLocation bottom) {
        simpleBlock(block, models().cubeBottomTop(name(block), DungeonsTakeover.prefix("block/" + name(block)), bottom, DungeonsTakeover.prefix("block/" + name(block) + "_top")));
    }

    public void cubeBottomTopAlt(Block block, ResourceLocation bottom, ResourceLocation top) {
        simpleBlock(block, models().cubeBottomTop(name(block), DungeonsTakeover.prefix("block/" + name(block)), bottom, top));
    }

    public void axisBlockNoRot(Block block) {
        simpleBlock(block, models().cubeColumn(name(block), DungeonsTakeover.prefix("block/" + name(block)), DungeonsTakeover.prefix("block/" + name(block) + "_top")));
    }

    public void cross(Block block) {
        simpleBlock(block, models().withExistingParent(name(block), mcLoc("block/cross")).renderType("cutout").texture("cross", DungeonsTakeover.prefix("block/" + name(block))));
    }

    public void offsetCross(Block block) {
        simpleBlock(block, models().withExistingParent(name(block), mcLoc("block/cross")).renderType("cutout").texture("cross", DungeonsTakeover.prefix("block/" + name(block))));
    }

    public void bushyLeaves(Block block, ResourceLocation particle) {
        simpleBlock(block, models().withExistingParent(name(block), DungeonsTakeover.prefix("block/bushy_leaves")).texture("texture", DungeonsTakeover.prefix("block/" + name(block))).texture("particle", particle));
    }

    public void doubleCross(Block block) {
        String name = name(block);
        ModelFile bottom = models().withExistingParent(name + "_bottom", mcLoc("block/cross")).renderType("cutout").texture("cross", DungeonsTakeover.prefix("block/" + name + "_bottom"));
        ModelFile top = models().withExistingParent(name + "_top", mcLoc("block/cross")).renderType("cutout").texture("cross", DungeonsTakeover.prefix("block/" + name + "_top"));

        getVariantBuilder(block).forAllStatesExcept(state -> {
            DoubleBlockHalf half = state.getValue(TallFlowerBlock.HALF);
            ModelFile model = half == DoubleBlockHalf.LOWER ? bottom : top;

            return ConfiguredModel.builder().modelFile(model).build();
        });
    }

    public void doubleCustomTopCrossBottom(Block block, String custom) {
        String name = name(block);
        ModelFile bottom = models().withExistingParent(name + "_bottom", mcLoc("block/cross")).renderType("cutout").texture("cross", DungeonsTakeover.prefix("block/" + name + "_bottom"));
        ModelFile top = models().getExistingFile(DungeonsTakeover.prefix("block/" + custom));

        getVariantBuilder(block).forAllStatesExcept(state -> {
            DoubleBlockHalf half = state.getValue(TallFlowerBlock.HALF);
            ModelFile model = half == DoubleBlockHalf.LOWER ? bottom : top;

            return ConfiguredModel.builder().modelFile(model).build();
        });
    }

    public void customBlockModel(Block block) {
        ModelFile model = models().getExistingFile(DungeonsTakeover.prefix("block/" + name(block)));

        getVariantBuilder(block).forAllStatesExcept(state -> ConfiguredModel.builder().modelFile(model).build());
    }

    public ModelFile cubeAllAlt(Block block, ResourceLocation texture) {
        return models().cubeAll(name(block), texture);
    }

    private ResourceLocation key(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }

    private String name(Block block) {
        return key(block).getPath();
    }
}
package com.ratrod.dungeonstakeover.datagen.parent;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ExpandedItemModelProvider extends ItemModelProvider {
    public ExpandedItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DungeonsTakeover.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

    }

    public void block(Block block) {
        ResourceLocation loc = BuiltInRegistries.BLOCK.getKey(block);
        this.getBuilder(loc.toString()).parent(new ModelFile.UncheckedModelFile(DungeonsTakeover.prefix("block/" + loc.getPath())));
    }

    public void wallInventory(Block block) {
        ResourceLocation loc = BuiltInRegistries.BLOCK.getKey(block);
        this.getBuilder(loc.toString()).parent(new ModelFile.UncheckedModelFile(DungeonsTakeover.prefix("block/" + loc.getPath() + "_inventory")));
    }

    public void blockBasicItem(Block block, ResourceLocation texture) {
        ResourceLocation loc = BuiltInRegistries.BLOCK.getKey(block);
        this.getBuilder(loc.toString())
                .parent(new ModelFile.UncheckedModelFile("minecraft:item/generated"))
                .texture("layer0", texture);
    }

    public void basicItem(Item item, ResourceLocation texture) {
        ResourceLocation loc = BuiltInRegistries.ITEM.getKey(item);
        this.getBuilder(loc.toString())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/generated")))
                .texture("layer0", texture);
    }

    public void handheldItem(Item item, ResourceLocation texture) {
        ResourceLocation loc = BuiltInRegistries.ITEM.getKey(item);
        this.getBuilder(loc.toString())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/handheld")))
                .texture("layer0", texture);
    }

    public void customItemModel(Item item, ResourceLocation model) {
        ResourceLocation loc = BuiltInRegistries.ITEM.getKey(item);
        this.getBuilder(loc.toString()).parent(new ModelFile.UncheckedModelFile(model));
    }

    public void blockVariant(Block block) {
        ResourceLocation loc = BuiltInRegistries.BLOCK.getKey(block);
        this.getBuilder(loc.toString()).parent(new ModelFile.UncheckedModelFile(DungeonsTakeover.prefix("block/" + loc.getPath() + "_0")));
    }
}
package com.ratrod.dungeonstakeover.datagen.parent;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ExpandedTagProvider {

    public abstract static class ExpandedBlockTagsProvider extends BlockTagsProvider {
        public ExpandedBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, modId, existingFileHelper);
        }

        protected void stoneBrickSet(Block base, Block stairs, Block slab, Block wall) {
            tag(BlockTags.STONE_BRICKS).add(base);
            tag(BlockTags.STAIRS).add(stairs);
            tag(BlockTags.SLABS).add(slab);
            tag(BlockTags.WALLS).add(wall);
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(base, stairs, slab, wall);
        }
    }

    public abstract static class ExpandedItemTagsProvider extends ItemTagsProvider {
        public ExpandedItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, TagsProvider<Block> blockTags, String modId, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, blockTags.contentsGetter(), modId, existingFileHelper);
        }

        protected void stoneBrickSet(Block base, Block stairs, Block slab, Block wall) {
            tag(ItemTags.STONE_BRICKS).add(base.asItem());
            tag(ItemTags.STAIRS).add(stairs.asItem());
            tag(ItemTags.SLABS).add(slab.asItem());
            tag(ItemTags.WALLS).add(wall.asItem());
        }
    }
}

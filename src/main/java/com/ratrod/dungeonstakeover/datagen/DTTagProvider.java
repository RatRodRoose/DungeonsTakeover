package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.datagen.parent.ExpandedTagProvider;
import com.ratrod.dungeonstakeover.registry.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class DTTagProvider {
    public static class BlocksProvider extends ExpandedTagProvider.ExpandedBlockTagsProvider {
        public BlocksProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, DungeonsTakeover.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            stoneBrickSet(DTBlocks.OLD_STONE_BRICKS.value(), DTBlocks.OLD_STONE_BRICK_STAIRS.value(), DTBlocks.OLD_STONE_BRICK_SLAB.value(), DTBlocks.OLD_STONE_BRICK_WALL.value());
            stoneBrickSet(DTBlocks.DECAYED_STONE_BRICKS.value(), DTBlocks.DECAYED_STONE_BRICK_STAIRS.value(), DTBlocks.DECAYED_STONE_BRICK_SLAB.value(), DTBlocks.DECAYED_STONE_BRICK_WALL.value());
            stoneBrickSet(DTBlocks.OVERGROWN_STONE_BRICKS.value(), DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.value(), DTBlocks.OVERGROWN_STONE_BRICK_SLAB.value(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.value());

            tag(BlockTags.DIRT).add(DTBlocks.SOGGY_GRASS_BLOCK.value(), DTBlocks.SOGGY_DIRT_BLOCK.value());
            tag(BlockTags.MINEABLE_WITH_SHOVEL).add(DTBlocks.SOGGY_GRASS_BLOCK.value(), DTBlocks.SOGGY_DIRT_BLOCK.value());

            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                    DTBlocks.TEMPLE_BRAZIER.value()
            );

            tag(DTTags.Blocks.BOSS_PROTECTION_BYPASS).add(
                    DTBlocks.MUSCARIA.value(),
                    DTBlocks.LARGE_MUSCARIA.value(),
                    DTBlocks.REED_PLANES.value(),
                    DTBlocks.SOGGY_FIDDLEHEAD.value(),
                    Blocks.GRASS,
                    Blocks.TALL_GRASS
            );
        }
    }

    public static class ItemsProvider extends ExpandedTagProvider.ExpandedItemTagsProvider {
        public ItemsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, BlockTagsProvider blockTags, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, blockTags, DungeonsTakeover.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            stoneBrickSet(DTBlocks.OLD_STONE_BRICKS.value(), DTBlocks.OLD_STONE_BRICK_STAIRS.value(), DTBlocks.OLD_STONE_BRICK_SLAB.value(), DTBlocks.OLD_STONE_BRICK_WALL.value());
            stoneBrickSet(DTBlocks.DECAYED_STONE_BRICKS.value(), DTBlocks.DECAYED_STONE_BRICK_STAIRS.value(), DTBlocks.DECAYED_STONE_BRICK_SLAB.value(), DTBlocks.DECAYED_STONE_BRICK_WALL.value());
            stoneBrickSet(DTBlocks.OVERGROWN_STONE_BRICKS.value(), DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.value(), DTBlocks.OVERGROWN_STONE_BRICK_SLAB.value(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.value());

            tag(ItemTags.DIRT).add(
                    DTBlocks.SOGGY_GRASS_BLOCK.value().asItem(),
                    DTBlocks.SOGGY_DIRT_BLOCK.value().asItem()
            );

            tag(ItemTags.SWORDS).add(DTItems.SOUL_KNIFE.value());
        }
    }

    public static class EntityTypesProvider extends EntityTypeTagsProvider {
        public EntityTypesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, DungeonsTakeover.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            tag(EntityTypeTags.FROG_FOOD).add(DTEntityTypes.CONJURED_SLIME.value());

            tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES).add(DTEntityTypes.CORRUPTED_CAULDRON.value());
            tag(Tags.EntityTypes.BOSSES).add(DTEntityTypes.CORRUPTED_CAULDRON.value());
        }
    }

    public static class BiomesProvider extends BiomeTagsProvider {
        public BiomesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, DungeonsTakeover.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            tag(BiomeTags.IS_OVERWORLD).add(DTBiomes.SOGGY_SWAMP);
            tag(BiomeTags.ALLOWS_SURFACE_SLIME_SPAWNS).add(DTBiomes.SOGGY_SWAMP);
            tag(BiomeTags.HAS_CLOSER_WATER_FOG).add(DTBiomes.SOGGY_SWAMP);
            tag(BiomeTags.INCREASED_FIRE_BURNOUT).add(DTBiomes.SOGGY_SWAMP);
            tag(BiomeTags.WATER_ON_MAP_OUTLINES).add(DTBiomes.SOGGY_SWAMP);

            tag(BiomeTags.HAS_MINESHAFT).add(DTBiomes.SOGGY_SWAMP);

            tag(Tags.Biomes.IS_SWAMP).add(DTBiomes.SOGGY_SWAMP);
            tag(Tags.Biomes.IS_WET_OVERWORLD).add(DTBiomes.SOGGY_SWAMP);
        }
    }
}

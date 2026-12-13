package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.datagen.parent.ExpandedTagProvider;
import com.ratrod.dungeonstakeover.registry.DTBiomes;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import com.ratrod.dungeonstakeover.registry.DTTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class DTTagProvider {
    public static class BlocksProvider extends ExpandedTagProvider.ExpandedBlockTagsProvider {
        public BlocksProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, DungeonsTakeover.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            stoneBrickSet(DTBlocks.OLD_STONE_BRICKS.get(), DTBlocks.OLD_STONE_BRICK_STAIRS.get(), DTBlocks.OLD_STONE_BRICK_SLAB.get(), DTBlocks.OLD_STONE_BRICK_WALL.get());
            stoneBrickSet(DTBlocks.DECAYED_STONE_BRICKS.get(), DTBlocks.DECAYED_STONE_BRICK_STAIRS.get(), DTBlocks.DECAYED_STONE_BRICK_SLAB.get(), DTBlocks.DECAYED_STONE_BRICK_WALL.get());
            stoneBrickSet(DTBlocks.OVERGROWN_STONE_BRICKS.get(), DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.get(), DTBlocks.OVERGROWN_STONE_BRICK_SLAB.get(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.get());

            tag(BlockTags.DIRT).add(DTBlocks.SOGGY_GRASS_BLOCK.get(), DTBlocks.SOGGY_DIRT_BLOCK.get());
            tag(BlockTags.MINEABLE_WITH_SHOVEL).add(DTBlocks.SOGGY_GRASS_BLOCK.get(), DTBlocks.SOGGY_DIRT_BLOCK.get());

            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                    DTBlocks.TEMPLE_BRAZIER.get()
            );

            tag(DTTags.Blocks.BOSS_PROTECTION_BYPASS).add(
                    DTBlocks.MUSCARIA.get(),
                    DTBlocks.LARGE_MUSCARIA.get(),
                    DTBlocks.REED_PLANES.get(),
                    DTBlocks.SOGGY_FIDDLEHEAD.get(),
                    Blocks.SHORT_GRASS,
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
            stoneBrickSet(DTBlocks.OLD_STONE_BRICKS.get(), DTBlocks.OLD_STONE_BRICK_STAIRS.get(), DTBlocks.OLD_STONE_BRICK_SLAB.get(), DTBlocks.OLD_STONE_BRICK_WALL.get());
            stoneBrickSet(DTBlocks.DECAYED_STONE_BRICKS.get(), DTBlocks.DECAYED_STONE_BRICK_STAIRS.get(), DTBlocks.DECAYED_STONE_BRICK_SLAB.get(), DTBlocks.DECAYED_STONE_BRICK_WALL.get());
            stoneBrickSet(DTBlocks.OVERGROWN_STONE_BRICKS.get(), DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.get(), DTBlocks.OVERGROWN_STONE_BRICK_SLAB.get(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.get());

            tag(ItemTags.DIRT).add(
                    DTBlocks.SOGGY_GRASS_BLOCK.get().asItem(),
                    DTBlocks.SOGGY_DIRT_BLOCK.get().asItem()
            );

            tag(ItemTags.SWORDS).add(DTItems.SOUL_KNIFE.get());

            tag(ItemTags.CROSSBOW_ENCHANTABLE).add(DTItems.SCATTER_CROSSBOW.get());
            tag(ItemTags.DURABILITY_ENCHANTABLE).add(DTItems.SCATTER_CROSSBOW.get());

            tag(ItemTags.HEAD_ARMOR).add(DTItems.CAULDRON_HELMET.get());
            tag(ItemTags.ARMOR_ENCHANTABLE).add(DTItems.CAULDRON_HELMET.get());
            tag(ItemTags.HEAD_ARMOR_ENCHANTABLE).add(DTItems.CAULDRON_HELMET.get());
            tag(ItemTags.DURABILITY_ENCHANTABLE).add(DTItems.CAULDRON_HELMET.get());
            tag(ItemTags.VANISHING_ENCHANTABLE).add(DTItems.CAULDRON_HELMET.get());
        }
    }

    public static class EntityTypesProvider extends EntityTypeTagsProvider {
        public EntityTypesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, DungeonsTakeover.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            tag(EntityTypeTags.FROG_FOOD).add(DTEntityTypes.CONJURED_SLIME.get());
            tag(EntityTypeTags.IMMUNE_TO_OOZING).add(DTEntityTypes.CONJURED_SLIME.get());
            tag(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE).add(DTEntityTypes.CONJURED_SLIME.get());
            tag(EntityTypeTags.NON_CONTROLLING_RIDER).add(DTEntityTypes.CONJURED_SLIME.get());

            tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER).add(DTEntityTypes.CORRUPTED_CAULDRON.get());
            tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES).add(DTEntityTypes.CORRUPTED_CAULDRON.get());
            tag(Tags.EntityTypes.BOSSES).add(DTEntityTypes.CORRUPTED_CAULDRON.get());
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

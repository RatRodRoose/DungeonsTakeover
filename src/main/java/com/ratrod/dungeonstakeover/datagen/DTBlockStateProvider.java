package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.DeathSignBlock;
import com.ratrod.dungeonstakeover.datagen.parent.ExpandedBlockStateProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class DTBlockStateProvider extends ExpandedBlockStateProvider {
    public DTBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        super.registerStatesAndModels();

        stoneBrickSet(DTBlocks.OLD_STONE_BRICKS.get(), (StairBlock) DTBlocks.OLD_STONE_BRICK_STAIRS.get(), (SlabBlock) DTBlocks.OLD_STONE_BRICK_SLAB.get(), DTBlocks.OLD_STONE_BRICK_WALL.get());
        stoneBrickSet(DTBlocks.DECAYED_STONE_BRICKS.get(), (StairBlock) DTBlocks.DECAYED_STONE_BRICK_STAIRS.get(), (SlabBlock) DTBlocks.DECAYED_STONE_BRICK_SLAB.get(), DTBlocks.DECAYED_STONE_BRICK_WALL.get());
        stoneBrickSet(DTBlocks.OVERGROWN_STONE_BRICKS.get(), (StairBlock) DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.get(), (SlabBlock) DTBlocks.OVERGROWN_STONE_BRICK_SLAB.get(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.get());

        cubeBottomTopSide(DTBlocks.SOGGY_GRASS_BLOCK.get(), DungeonsTakeover.prefix("block/soggy_dirt"));
        simpleBlock(DTBlocks.SOGGY_DIRT_BLOCK.get());

        doubleCross(DTBlocks.REED_PLANES.get());
        cross(DTBlocks.SOGGY_FIDDLEHEAD.get());
        doubleCustomTopCrossBottom(DTBlocks.LILY_LITTER.get(), "lily_litter_top");

        customBlockModel(DTBlocks.TEMPLE_BRAZIER.get());
        deathSign();
        customBlockModel(DTBlocks.MUSCARIA.get());
        customBlockModel(DTBlocks.LARGE_MUSCARIA.get());
        bossSummoner();
        mobSummoner();
    }

    private void bossSummoner() {
        ModelFile model = models().getExistingFile(DungeonsTakeover.prefix("block/boss_summoner"));

        getVariantBuilder(DTBlocks.BOSS_SUMMONER.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
    }

    private void mobSummoner() {
        ModelFile model = models().getExistingFile(DungeonsTakeover.prefix("block/mob_summoner"));

        getVariantBuilder(DTBlocks.MOB_SUMMONER.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
    }

    private void deathSign() {
        ModelFile flat = models().getExistingFile(DungeonsTakeover.prefix("block/death_sign"));
        ModelFile tilted = models().getExistingFile(DungeonsTakeover.prefix("block/death_sign_45"));

        getVariantBuilder(DTBlocks.DEATH_SIGN.get()).forAllStates(state -> {
            int rotation = state.getValue(DeathSignBlock.ROTATION);

            return ConfiguredModel.builder()
                    .modelFile(rotation % 2 == 0 ? flat : tilted)
                    .rotationY(rotation / 2 * 90)
                    .build();
        });
    }
}

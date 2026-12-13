package com.ratrod.dungeonstakeover.datagen;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.DeathSignBlock;
import com.ratrod.dungeonstakeover.datagen.parent.ExpandedBlockStateProvider;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;

public class DTBlockStateProvider extends ExpandedBlockStateProvider {
    public DTBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        super.registerStatesAndModels();

        stoneBrickSet(DTBlocks.OLD_STONE_BRICKS.value(), (StairBlock) DTBlocks.OLD_STONE_BRICK_STAIRS.value(), (SlabBlock) DTBlocks.OLD_STONE_BRICK_SLAB.value(), DTBlocks.OLD_STONE_BRICK_WALL.value());
        stoneBrickSet(DTBlocks.DECAYED_STONE_BRICKS.value(), (StairBlock) DTBlocks.DECAYED_STONE_BRICK_STAIRS.value(), (SlabBlock) DTBlocks.DECAYED_STONE_BRICK_SLAB.value(), DTBlocks.DECAYED_STONE_BRICK_WALL.value());
        stoneBrickSet(DTBlocks.OVERGROWN_STONE_BRICKS.value(), (StairBlock) DTBlocks.OVERGROWN_STONE_BRICK_STAIRS.value(), (SlabBlock) DTBlocks.OVERGROWN_STONE_BRICK_SLAB.value(), DTBlocks.OVERGROWN_STONE_BRICK_WALL.value());

        cubeBottomTopSide(DTBlocks.SOGGY_GRASS_BLOCK.value(), DungeonsTakeover.prefix("block/soggy_dirt"));
        simpleBlock(DTBlocks.SOGGY_DIRT_BLOCK.value());

        doubleCross(DTBlocks.REED_PLANES.value());
        cross(DTBlocks.SOGGY_FIDDLEHEAD.value());
        doubleCustomTopCrossBottom(DTBlocks.LILY_LITTER.value(), "lily_litter_top");

        customBlockModel(DTBlocks.TEMPLE_BRAZIER.value());
        deathSign();
        customBlockModel(DTBlocks.MUSCARIA.value());
        customBlockModel(DTBlocks.LARGE_MUSCARIA.value());
        bossSummoner();
        mobSummoner();
    }

    private void bossSummoner() {
        ModelFile model = models().getExistingFile(DungeonsTakeover.prefix("block/boss_summoner"));

        getVariantBuilder(DTBlocks.BOSS_SUMMONER.value()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
    }

    private void mobSummoner() {
        ModelFile model = models().getExistingFile(DungeonsTakeover.prefix("block/mob_summoner"));

        getVariantBuilder(DTBlocks.MOB_SUMMONER.value()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
    }

    private void deathSign() {
        ModelFile flat = models().getExistingFile(DungeonsTakeover.prefix("block/death_sign"));
        ModelFile tilted = models().getExistingFile(DungeonsTakeover.prefix("block/death_sign_45"));

        getVariantBuilder(DTBlocks.DEATH_SIGN.value()).forAllStates(state -> {
            int rotation = state.getValue(DeathSignBlock.ROTATION);

            return ConfiguredModel.builder()
                    .modelFile(rotation % 2 == 0 ? flat : tilted)
                    .rotationY(rotation / 2 * 90)
                    .build();
        });
    }
}

package com.ratrod.dungeonstakeover.common.block;

import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.SpreadingSnowyDirtBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.neoforged.neoforge.common.util.TriState;

public class SoggyGrassBlock extends GrassBlock {
    public static final BooleanProperty NO_SAPLINGS = BooleanProperty.create("no_saplings");

    public SoggyGrassBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(SNOWY, false).setValue(NO_SAPLINGS, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SNOWY, NO_SAPLINGS);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!SpreadingSnowyDirtBlock.canBeGrass(state, level, pos)) {
            if (!level.isAreaLoaded(pos, 1)) return;
            level.setBlockAndUpdate(pos, DTBlocks.SOGGY_DIRT_BLOCK.get().defaultBlockState());
            return;
        }

        super.randomTick(state, level, pos, random);
    }

    @Override
    public TriState canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, BlockState plant) {
        if (state.getValue(NO_SAPLINGS) && plant.is(BlockTags.SAPLINGS)) {
            return TriState.FALSE;
        }

        return super.canSustainPlant(state, level, soilPosition, facing, plant);
    }
}

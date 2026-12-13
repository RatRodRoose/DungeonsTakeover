package com.ratrod.dungeonstakeover.common.block;

import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraftforge.common.IPlantable;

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
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!canBeGrass(state, level, pos)) {
            if (!level.isAreaLoaded(pos, 1)) return;
            level.setBlockAndUpdate(pos, DTBlocks.SOGGY_DIRT_BLOCK.value().defaultBlockState());
            return;
        }

        super.randomTick(state, level, pos, random);
    }

    @Override
    public boolean canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, IPlantable plantable) {
        if (state.getValue(NO_SAPLINGS) && plantable.getPlant(level, soilPosition).is(BlockTags.SAPLINGS)) {
            return false;
        }

        return super.canSustainPlant(state, level, soilPosition, facing, plantable);
    }

    private static boolean canBeGrass(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        BlockPos above = pPos.above();
        BlockState aboveState = pLevel.getBlockState(above);

        if (aboveState.is(Blocks.SNOW) && aboveState.getValue(SnowLayerBlock.LAYERS) == 1) {
            return true;
        }

        if (aboveState.getFluidState().getAmount() == 8) {
            return false;
        }

        int lightBlockInto = LightEngine.getLightBlockInto(pLevel, pState, pPos, aboveState, above, Direction.UP, aboveState.getLightBlock(pLevel, above));
        return lightBlockInto < pLevel.getMaxLightLevel();
    }
}

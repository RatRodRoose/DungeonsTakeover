package com.ratrod.dungeonstakeover.util;

import com.ratrod.dungeonstakeover.registry.DTBlocks;
import com.ratrod.dungeonstakeover.registry.DTItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.nikdo53.neobackports.registry.DeferredBlock;

import java.util.function.Supplier;

public class RegistryUtil {
    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        return registerBlock(name, block, new Item.Properties());
    }

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block, Item.Properties properties) {
        DeferredBlock<T> registeredBlock = DTBlocks.BLOCK.register(name, block);
        DTItems.ITEM.register(name, () -> new BlockItem(registeredBlock.value(), properties));
        return registeredBlock;
    }

    public static <T extends Block> DeferredBlock<T> registerBlockNoItem(String name, Supplier<T> block) {
        return DTBlocks.BLOCK.register(name, block);
    }

    public static DeferredBlock<Block> registerStairs(String name, DeferredBlock<? extends Block> block) {
        return registerBlock(name, () -> new StairBlock(block.value().defaultBlockState(), BlockBehaviour.Properties.copy(block.value())));
    }

    public static DeferredBlock<Block> registerSlabs(String name, DeferredBlock<? extends Block> block) {
        return registerBlock(name, () -> new SlabBlock(BlockBehaviour.Properties.copy(block.value())));
    }

    public static DeferredBlock<FenceBlock> registerFence(String name, DeferredBlock<? extends Block> block) {
        return registerBlock(name, () -> new FenceBlock(BlockBehaviour.Properties.copy(block.value()).forceSolidOn()));
    }

    public static DeferredBlock<FenceGateBlock> registerFenceGate(String name, DeferredBlock<? extends Block> block, WoodType woodType) {
        return registerBlock(name, () -> new FenceGateBlock(BlockBehaviour.Properties.copy(block.value()).forceSolidOn(), woodType));
    }

    public static DeferredBlock<ButtonBlock> registerWoodenButton(String name, DeferredBlock<? extends Block> block, BlockSetType blockSetType) {
        return registerBlock(name, () -> new ButtonBlock(
                BlockBehaviour.Properties.copy(block.value()).noCollission().strength(0.5F),
                blockSetType,
                30,
                true
        ));
    }

    public static DeferredBlock<PressurePlateBlock> registerWoodenPressurePlate(String name, DeferredBlock<? extends Block> block, BlockSetType blockSetType) {
        return registerBlock(name, () -> new PressurePlateBlock(
                PressurePlateBlock.Sensitivity.EVERYTHING,
                BlockBehaviour.Properties.copy(block.value()).forceSolidOn().noCollission().strength(0.5F),
                blockSetType
        ));
    }

    public static DeferredBlock<WallBlock> registerWalls(String name, DeferredBlock<? extends Block> block) {
        return registerBlock(name, () -> new WallBlock(BlockBehaviour.Properties.copy(block.value()).forceSolidOn()));
    }

    public static RotatedPillarBlock log(MapColor pTopMapColor, MapColor pSideMapColor) {
        return new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor((p_152624_) -> {
            return p_152624_.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? pTopMapColor : pSideMapColor;
        }).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava());
    }

    private static Boolean ocelotOrParrot(BlockState p_50822_, BlockGetter p_50823_, BlockPos p_50824_, EntityType<?> p_50825_) {
        return (boolean)(p_50825_ == EntityType.OCELOT || p_50825_ == EntityType.PARROT);
    }

    private static boolean never(BlockState p_50806_, BlockGetter p_50807_, BlockPos p_50808_) {
        return false;
    }
}

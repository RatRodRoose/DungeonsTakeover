package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.*;
import com.ratrod.dungeonstakeover.util.RegistryUtil;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTBlocks {
    public static final DeferredRegister.Blocks BLOCK = DeferredRegister.createBlocks(DungeonsTakeover.MOD_ID);

    public static final DeferredBlock<Block> OLD_STONE_BRICKS = RegistryUtil.registerBlock("old_stone_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> DECAYED_STONE_BRICKS = RegistryUtil.registerBlock("decayed_stone_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> OVERGROWN_STONE_BRICKS = RegistryUtil.registerBlock("overgrown_stone_bricks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));

    public static final DeferredBlock<Block> OLD_STONE_BRICK_STAIRS = RegistryUtil.registerStairs("old_stone_brick_stairs", OLD_STONE_BRICKS);
    public static final DeferredBlock<Block> DECAYED_STONE_BRICK_STAIRS = RegistryUtil.registerStairs("decayed_stone_brick_stairs", DECAYED_STONE_BRICKS);
    public static final DeferredBlock<Block> OVERGROWN_STONE_BRICK_STAIRS = RegistryUtil.registerStairs("overgrown_stone_brick_stairs", OVERGROWN_STONE_BRICKS);

    public static final DeferredBlock<Block> OLD_STONE_BRICK_SLAB = RegistryUtil.registerSlabs("old_stone_brick_slab", OLD_STONE_BRICKS);
    public static final DeferredBlock<Block> DECAYED_STONE_BRICK_SLAB = RegistryUtil.registerSlabs("decayed_stone_brick_slab", DECAYED_STONE_BRICKS);
    public static final DeferredBlock<Block> OVERGROWN_STONE_BRICK_SLAB = RegistryUtil.registerSlabs("overgrown_stone_brick_slab", OVERGROWN_STONE_BRICKS);

    public static final DeferredBlock<WallBlock> OLD_STONE_BRICK_WALL = RegistryUtil.registerWalls("old_stone_brick_wall", OLD_STONE_BRICKS);
    public static final DeferredBlock<WallBlock> DECAYED_STONE_BRICK_WALL = RegistryUtil.registerWalls("decayed_stone_brick_wall", DECAYED_STONE_BRICKS);
    public static final DeferredBlock<WallBlock> OVERGROWN_STONE_BRICK_WALL = RegistryUtil.registerWalls("overgrown_stone_brick_wall", OVERGROWN_STONE_BRICKS);

    public static final DeferredBlock<SoggyGrassBlock> SOGGY_GRASS_BLOCK = RegistryUtil.registerBlock("soggy_grass_block", () -> new SoggyGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SOGGY_DIRT_BLOCK = RegistryUtil.registerBlock("soggy_dirt", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT)));

    public static final DeferredBlock<BrazierBlock> TEMPLE_BRAZIER = RegistryUtil.registerBlock("temple_brazier", () -> new BrazierBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).lightLevel(state -> 15)));
    public static final DeferredBlock<ReedPlanesBlock> REED_PLANES = RegistryUtil.registerBlock("reed_planes", () -> new ReedPlanesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).replaceable().noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<BushBlock> SOGGY_FIDDLEHEAD = RegistryUtil.registerBlock("soggy_fiddlehead", () -> new GenericBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)));
    public static final DeferredBlock<BushBlock> MUSCARIA = RegistryUtil.registerBlock("muscaria", () -> new GenericBushBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).replaceable().noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<BushBlock> LARGE_MUSCARIA = RegistryUtil.registerBlock("large_muscaria", () -> new GenericBushBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).replaceable().noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<LilyLitterBlock> LILY_LITTER = RegistryUtil.registerBlock("lily_litter", () -> new LilyLitterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).replaceable().noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<DeathSignBlock> DEATH_SIGN = RegistryUtil.registerBlock("death_sign", () -> new DeathSignBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)));
    public static final DeferredBlock<BossSummonerBlock> BOSS_SUMMONER = RegistryUtil.registerBlock("boss_summoner", () -> new BossSummonerBlock(BlockBehaviour.Properties.of().replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<MobSummonerBlock> MOB_SUMMONER = RegistryUtil.registerBlock("mob_summoner", () -> new MobSummonerBlock(BlockBehaviour.Properties.of().replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().pushReaction(PushReaction.DESTROY)));


}

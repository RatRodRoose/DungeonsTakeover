package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.entity.BossSummonerBlockEntity;
import com.ratrod.dungeonstakeover.common.block.entity.MobSummonerBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPE = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BossSummonerBlockEntity>> BOSS_SUMMONER = BLOCK_ENTITY_TYPE.register("boss_summoner", () -> BlockEntityType.Builder.of(BossSummonerBlockEntity::new, DTBlocks.BOSS_SUMMONER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MobSummonerBlockEntity>> MOB_SUMMONER = BLOCK_ENTITY_TYPE.register("mob_summoner", () -> BlockEntityType.Builder.of(MobSummonerBlockEntity::new, DTBlocks.MOB_SUMMONER.get()).build(null));
}

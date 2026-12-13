package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class DTTags {
    public static final class Blocks {
        public static final TagKey<Block> BOSS_PROTECTION_BYPASS = BlockTags.create(DungeonsTakeover.prefix("boss_protection_bypass"));
    }

    private static <T> TagKey<T> tag(ResourceKey<Registry<T>> registry, String path) {
        return TagKey.create(registry, DungeonsTakeover.prefix(path));
    }
}

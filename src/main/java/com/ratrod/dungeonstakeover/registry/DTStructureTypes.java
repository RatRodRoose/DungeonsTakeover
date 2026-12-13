package com.ratrod.dungeonstakeover.registry;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.structure.DTFlatJigsawStructure;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.nikdo53.neobackports.registry.DeferredHolder;
import net.nikdo53.neobackports.registry.DeferredRegisterTyped;

public class DTStructureTypes {
    public static final DeferredRegisterTyped<StructureType<?>> STRUCTURE_TYPE = DeferredRegisterTyped.create(BuiltInRegistries.STRUCTURE_TYPE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<StructureType<?>, StructureType<DTFlatJigsawStructure>> FLAT_JIGSAW = STRUCTURE_TYPE.register("flat_jigsaw", () -> DTFlatJigsawStructure.TYPE);
}
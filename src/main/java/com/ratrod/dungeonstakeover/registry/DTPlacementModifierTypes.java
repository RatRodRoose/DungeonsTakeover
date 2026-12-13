package com.ratrod.dungeonstakeover.registry;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.InSquareBBPlacement;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.LowestHeightPlacement;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.SurfaceAreaCheckPlacement;
import com.ratrod.dungeonstakeover.common.worldgen.placement_modifier.SurfaceCheckPlacement;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class DTPlacementModifierTypes {
    private static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPES = DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, DungeonsTakeover.MOD_ID);

    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<InSquareBBPlacement>> IN_BB_SQUARE = registerModifier("in_bb_square", () -> InSquareBBPlacement.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<SurfaceCheckPlacement>> SURFACE_CHECK = registerModifier("surface_check", () -> SurfaceCheckPlacement.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<SurfaceAreaCheckPlacement>> SURFACE_AREA_CHECK = registerModifier("surface_area_check", () -> SurfaceAreaCheckPlacement.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<LowestHeightPlacement>> PICK_LOWEST_HEIGHT = registerModifier("pick_lowest_height", () -> LowestHeightPlacement.CODEC);

    private static <P extends PlacementModifier> DeferredHolder<PlacementModifierType<?>, PlacementModifierType<P>> registerModifier(String id, Supplier<MapCodec<P>> codecSup) {
        return PLACEMENT_MODIFIER_TYPES.register(id, () -> codecSup::get);
    }

    public static ImmutableList<DeferredHolder<PlacementModifierType<?>, ? extends PlacementModifierType<?>>> getModifiers() {
        return ImmutableList.copyOf(PLACEMENT_MODIFIER_TYPES.getEntries());
    }

    public static void register(IEventBus eventBus) {
        PLACEMENT_MODIFIER_TYPES.register(eventBus);
    }
}
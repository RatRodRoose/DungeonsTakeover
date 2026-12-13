package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTTags;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = DungeonsTakeover.MOD_ID)
public class DTBossStructureProtection {
    private static final List<ProtectedArea> PROTECTED_AREAS = List.of(new ProtectedArea("cauldron_camp", DTEntityTypes.CORRUPTED_CAULDRON));

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();

        if (!player.isCreative() && isProtected(event.getLevel(), event.getState(), event.getPos())) {
            react(player, event);
        }
    }

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (event.getEntity() instanceof Player player && !player.isCreative() && isProtected(event.getLevel(), event.getPlacedBlock(), event.getPos())) {
            react(player, event);
        }
    }

    private static void react(Player pPlayer, ICancellableEvent pEvent) {
        pEvent.setCanceled(true);

        if (pEvent instanceof BlockEvent.EntityPlaceEvent) {
            pPlayer.inventoryMenu.sendAllDataToRemote();
        }

        pPlayer.displayClientMessage(Component.translatable("message.dungeonstakeover.boss_area.protected"), true);
    }

    private static boolean isProtected(LevelAccessor pLevel, BlockState pState, BlockPos pPos) {
        if (pState.is(DTTags.Blocks.BOSS_PROTECTION_BYPASS)) {
            return false;
        }

        if (!(pLevel instanceof ServerLevel level)) {
            return false;
        }

        for (ProtectedArea area : PROTECTED_AREAS) {
            if (area.hasLiveBoss(level, pPos)) {
                return true;
            }
        }

        return false;
    }

    private record ProtectedArea(ResourceKey<Structure> structure, Supplier<? extends EntityType<?>> bossType) {
        private ProtectedArea(String structureId, Supplier<? extends EntityType<?>> bossType) {
            this(ResourceKey.create(Registries.STRUCTURE, DungeonsTakeover.prefix(structureId)), bossType);
        }

        private boolean hasLiveBoss(ServerLevel pLevel, BlockPos pPos) {
            Structure structure = pLevel.registryAccess().registryOrThrow(Registries.STRUCTURE).get(this.structure);

            if (structure == null) {
                return false;
            }

            StructureStart start = pLevel.structureManager().getStructureAt(pPos, structure);

            if (!start.isValid()) {
                return false;
            }

            EntityType<?> boss = this.bossType.get();
            AABB area = AABB.of(start.getBoundingBox()).inflate(8.0);
            return !pLevel.getEntitiesOfClass(LivingEntity.class, area, entity -> entity.getType() == boss && entity.isAlive()).isEmpty();
        }
    }
}

package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber(modid = DungeonsTakeover.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DTCommonSetup {
    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DTEffeks.register();
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(DTEntityTypes.CONJURED_SLIME.value(), ConjuredSlime.createAttributes().build());
        event.put(DTEntityTypes.CORRUPTED_CAULDRON.value(), CorruptedCauldron.createAttributes().build());
    }

    @SubscribeEvent
    public static void modifyAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, DTAttributes.SOUL_GATHERING.value());
    }
}

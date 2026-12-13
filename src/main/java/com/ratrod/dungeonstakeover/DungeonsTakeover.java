package com.ratrod.dungeonstakeover;

import com.mojang.logging.LogUtils;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.registry.*;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

import java.util.Locale;

@Mod(DungeonsTakeover.MOD_ID)
public class DungeonsTakeover {
    public static final String MOD_ID = "dungeonstakeover";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DungeonsTakeover(IEventBus modEventBus, ModContainer modContainer) {
        DTConfigManager.registerConfigs(modContainer);

        DTBlocks.BLOCK.register(modEventBus);
        DTBlockEntities.BLOCK_ENTITY_TYPE.register(modEventBus);
        DTParticleTypes.PARTICLE_TYPE.register(modEventBus);
        DTFeatures.FEATURE.register(modEventBus);
        DTBlockStateProviderTypes.BLOCK_STATE_PROVIDER_TYPES.register(modEventBus);
        DTAttributes.ATTRIBUTE.register(modEventBus);
        DTAttachments.ATTACHMENT_TYPE.register(modEventBus);
        DTEntityTypes.ENTITY_TYPE.register(modEventBus);
        DTCreativeModeTabs.CREATIVE_MODE_TAB.register(modEventBus);
        DTItems.ITEM.register(modEventBus);
        DTMobEffects.MOB_EFFECT.register(modEventBus);
        DTArmorMaterials.ARMOR_MATERIAL.register(modEventBus);
        DTSoundEvents.SOUND_EVENT.register(modEventBus);
        DTBiomes.bootstrap();
        DTConfiguredFeatures.bootstrap();
        DTPlacedFeatures.bootstrap();
        DTPlacementModifierTypes.register(modEventBus);
        DTStructurePlacements.STRUCTURE_PLACEMENT_TYPE.register(modEventBus);
        DTStructureTypes.STRUCTURE_TYPE.register(modEventBus);
        DTLootModifiers.GLOBAL_LOOT_MODIFIER_SERIALIZERS.register(modEventBus);


        modEventBus.addListener(DTNetwork::register);
    }

    public static ResourceLocation prefix(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path.toLowerCase(Locale.ROOT));
    }
}

package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.particles.FireflyParticle;
import com.ratrod.dungeonstakeover.client.renderers.boss.CorruptedCauldronRenderer;
import com.ratrod.dungeonstakeover.client.renderers.gui.SoulBarRenderer;
import com.ratrod.dungeonstakeover.client.renderers.hostile.ConjuredSlimeRenderer;
import com.ratrod.dungeonstakeover.client.renderers.layers.CauldronHelmetLayer;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.client.renderers.misc.ArchIllagerRenderer;
import com.ratrod.dungeonstakeover.client.renderers.misc.ConjuredFireRenderer;
import com.ratrod.dungeonstakeover.client.renderers.misc.EmptyEntityRenderer;
import com.ratrod.dungeonstakeover.client.renderers.projectile.ConjuredBallRenderer;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import com.ratrod.dungeonstakeover.registry.DTKeybinds;
import com.ratrod.dungeonstakeover.registry.DTParticleTypes;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = DungeonsTakeover.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DTClientSetup {

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DTModelLayers.CONJURED_SLIME, DTModelLayers.CONJURED_SLIME_LAYER);
        event.registerLayerDefinition(DTModelLayers.CONJURED_SLIME_OUTER, DTModelLayers.CONJURED_SLIME_OUTER_LAYER);
        event.registerLayerDefinition(DTModelLayers.CONJURED_BALL, DTModelLayers.CONJURED_BALL_LAYER);
        event.registerLayerDefinition(DTModelLayers.CONJURED_FIRE, DTModelLayers.CONJURED_FIRE_LAYER);
        event.registerLayerDefinition(DTModelLayers.CORRUPTED_CAULDRON, DTModelLayers.CORRUPTED_CAULDRON_LAYER);
        event.registerLayerDefinition(DTModelLayers.CORRUPTED_CAULDRON_FIRE, DTModelLayers.CORRUPTED_CAULDRON_FIRE_LAYER);
        event.registerLayerDefinition(DTModelLayers.CAULDRON_HELMET, DTModelLayers.CAULDRON_HELMET_LAYER);
        event.registerLayerDefinition(DTModelLayers.ARCH_ILLAGER, DTModelLayers.ARCH_ILLAGER_LAYER);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DTEntityTypes.CONJURED_SLIME.value(), ConjuredSlimeRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.CONJURED_BALL.value(), ConjuredBallRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.CONJURED_FIRE.value(), ConjuredFireRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.ACID_BOMB.value(), EmptyEntityRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.MOB_SUMMON_ORB.value(), EmptyEntityRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.ARCH_ILLAGER_APPARITION.value(), ArchIllagerRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.CORRUPTED_CAULDRON.value(), CorruptedCauldronRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(DTParticleTypes.FIREFLY.value(), FireflyParticle.Provider::new);
    }

    @SubscribeEvent
    public static void registerItemProperties(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(DTItems.SCATTER_CROSSBOW.value(), new ResourceLocation("pull"), (stack, level, entity, seed) -> {
                if (entity == null) {
                    return 0.0F;
                }

                return CrossbowItem.isCharged(stack) ? 0.0F : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / (float) CrossbowItem.getChargeDuration(stack);
            });

            ItemProperties.register(DTItems.SCATTER_CROSSBOW.value(), new ResourceLocation("pulling"), (stack, level, entity, seed) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);

            ItemProperties.register(DTItems.SCATTER_CROSSBOW.value(), new ResourceLocation("charged"), (stack, level, entity, seed) ->
                    CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);

            ItemProperties.register(DTItems.SCATTER_CROSSBOW.value(), new ResourceLocation("firework"), (stack, level, entity, seed) ->
                    CrossbowItem.containsChargedProjectile(stack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F);
        });
    }

    @SubscribeEvent
    public static void addRenderLayers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            PlayerRenderer playerRenderer = event.getSkin(skin);
            playerRenderer.addLayer(new CauldronHelmetLayer<>(playerRenderer, event.getEntityModels()));
        }

        for (EntityType<?> entityType : ForgeRegistries.ENTITY_TYPES.getValues()) {
            if (entityType != EntityType.PLAYER) {
                addCauldronHelmetLayer(event, getRenderer(event, entityType));
            }
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static EntityRenderer<?> getRenderer(EntityRenderersEvent.AddLayers event, EntityType<?> pEntityType) {
        return event.getRenderer((EntityType) pEntityType);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addCauldronHelmetLayer(EntityRenderersEvent.AddLayers event, EntityRenderer<?> pRenderer) {
        if (pRenderer instanceof LivingEntityRenderer<?, ?> livingRenderer && livingRenderer.getModel() instanceof HumanoidModel) {
            ((LivingEntityRenderer) livingRenderer).addLayer(new CauldronHelmetLayer((RenderLayerParent) livingRenderer, event.getEntityModels()));
        }
    }

    @SubscribeEvent
    public static void registerGuiOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAbove(VanillaGuiOverlay.HOTBAR.id(), "soul_bar", (gui, guiGraphics, partialTick, screenWidth, screenHeight) -> SoulBarRenderer.render(guiGraphics));
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(DTKeybinds.ARTIFACT_MENU);
    }
}

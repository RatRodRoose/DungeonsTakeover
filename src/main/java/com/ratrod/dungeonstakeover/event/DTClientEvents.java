package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.camera.ScreenShakeHandler;
import com.ratrod.dungeonstakeover.client.extensions.CauldronHelmetExtensions;
import com.ratrod.dungeonstakeover.client.misc.SoggySwampDrizzle;
import com.ratrod.dungeonstakeover.client.misc.SoggySwampFog;
import com.ratrod.dungeonstakeover.client.misc.SoggySwampMist;
import com.ratrod.dungeonstakeover.client.particles.FireflyParticle;
import com.ratrod.dungeonstakeover.client.renderers.boss.CorruptedCauldronRenderer;
import com.ratrod.dungeonstakeover.client.renderers.hostile.ConjuredSlimeRenderer;
import com.ratrod.dungeonstakeover.client.renderers.layers.CauldronHelmetLayer;
import com.ratrod.dungeonstakeover.client.renderers.layers.DTModelLayers;
import com.ratrod.dungeonstakeover.client.renderers.gui.BossbarRenderers;
import com.ratrod.dungeonstakeover.client.renderers.misc.ArchIllagerRenderer;
import com.ratrod.dungeonstakeover.client.renderers.misc.ConjuredFireRenderer;
import com.ratrod.dungeonstakeover.client.renderers.misc.EmptyEntityRenderer;
import com.ratrod.dungeonstakeover.client.renderers.gui.SoulBarRenderer;
import com.ratrod.dungeonstakeover.client.renderers.projectile.ConjuredBallRenderer;
import com.ratrod.dungeonstakeover.client.sound.BiomeMusic;
import com.ratrod.dungeonstakeover.client.sound.BossMusic;
import com.mojang.blaze3d.platform.InputConstants;
import com.ratrod.dungeonstakeover.client.gui.ArtifactWheelScreen;
import com.ratrod.dungeonstakeover.registry.DTKeybinds;
import com.ratrod.dungeonstakeover.common.item.UniqueItem;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import com.ratrod.dungeonstakeover.registry.DTParticleTypes;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Options;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.Input;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(modid = DungeonsTakeover.MOD_ID, value = Dist.CLIENT)
public class DTClientEvents {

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
        event.registerEntityRenderer(DTEntityTypes.CONJURED_SLIME.get(), ConjuredSlimeRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.CONJURED_BALL.get(), ConjuredBallRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.CONJURED_FIRE.get(), ConjuredFireRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.ACID_BOMB.get(), EmptyEntityRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.MOB_SUMMON_ORB.get(), EmptyEntityRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.ARCH_ILLAGER_APPARITION.get(), ArchIllagerRenderer::new);
        event.registerEntityRenderer(DTEntityTypes.CORRUPTED_CAULDRON.get(), CorruptedCauldronRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(DTParticleTypes.FIREFLY.get(), FireflyParticle.Provider::new);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(CauldronHelmetExtensions.INSTANCE, DTItems.CAULDRON_HELMET);
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (!(event.getItemStack().getItem() instanceof UniqueItem) || event.getToolTip().isEmpty()) {
            return;
        }

        event.getToolTip().add(1, Component.translatable("tooltip.dungeonstakeover.unique").withStyle(ChatFormatting.GOLD));
    }

    @SubscribeEvent
    public static void registerItemProperties(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(DTItems.SCATTER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("pull"), (stack, level, entity, seed) -> {
                if (entity == null) {
                    return 0.0F;
                }

                return CrossbowItem.isCharged(stack) ? 0.0F : (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / (float) CrossbowItem.getChargeDuration(stack, entity);
            });

            ItemProperties.register(DTItems.SCATTER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("pulling"), (stack, level, entity, seed) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);

            ItemProperties.register(DTItems.SCATTER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("charged"), (stack, level, entity, seed) ->
                    CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);

            ItemProperties.register(DTItems.SCATTER_CROSSBOW.get(), ResourceLocation.withDefaultNamespace("firework"), (stack, level, entity, seed) -> {
                ChargedProjectiles charged = stack.get(DataComponents.CHARGED_PROJECTILES);
                return charged != null && charged.contains(Items.FIREWORK_ROCKET) ? 1.0F : 0.0F;
            });
        });
    }

    @SubscribeEvent
    public static void addRenderLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model skin : event.getSkins()) {
            PlayerRenderer playerRenderer = event.getSkin(skin);
            playerRenderer.addLayer(new CauldronHelmetLayer<>(playerRenderer, event.getEntityModels()));
        }

        for (EntityType<?> entityType : event.getEntityTypes()) {
            if (entityType != EntityType.PLAYER) {
                addCauldronHelmetLayer(event, event.getRenderer(entityType));
            }
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addCauldronHelmetLayer(EntityRenderersEvent.AddLayers event, EntityRenderer<?> pRenderer) {
        if (pRenderer instanceof LivingEntityRenderer<?, ?> livingRenderer && livingRenderer.getModel() instanceof HumanoidModel) {
            ((LivingEntityRenderer) livingRenderer).addLayer(new CauldronHelmetLayer((RenderLayerParent) livingRenderer, event.getEntityModels()));
        }
    }

    @SubscribeEvent
    public static void onBossBarProgress(CustomizeGuiOverlayEvent.BossEventProgress event) {
        BossbarRenderers.renderBossBar(event);
    }

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR, DungeonsTakeover.prefix("soul_bar"), (guiGraphics, deltaTracker) -> SoulBarRenderer.render(guiGraphics));
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(DTKeybinds.ARTIFACT_MENU);
    }

    @SubscribeEvent
    public static void onComputeFogColor(ViewportEvent.ComputeFogColor event) {
        SoggySwampFog.modifyFogColor(event);
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        SoggySwampFog.modifyFogDistance(event);
    }

    @SubscribeEvent
    public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        ScreenShakeHandler.modifyCameraAngles(event);
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        SoggySwampDrizzle.render(event);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.screen == null && DTKeybinds.ARTIFACT_MENU.consumeClick() && ArtifactWheelScreen.hasArtifacts(mc.player)) {
            mc.setScreen(new ArtifactWheelScreen());
        }

        BossMusic.tick();
        BiomeMusic.tick();
        SoggySwampFog.tick();
        SoggySwampDrizzle.tick();
        SoggySwampMist.tick();
        ScreenShakeHandler.clientTick();
    }

    @SubscribeEvent
    public static void onMovementInputUpdate(MovementInputUpdateEvent event) {
        Minecraft mc = Minecraft.getInstance();

        if (!(mc.screen instanceof ArtifactWheelScreen)) {
            return;
        }

        Input input = event.getInput();
        Options options = mc.options;
        long window = mc.getWindow().getWindow();

        input.up = InputConstants.isKeyDown(window, options.keyUp.getKey().getValue());
        input.down = InputConstants.isKeyDown(window, options.keyDown.getKey().getValue());
        input.left = InputConstants.isKeyDown(window, options.keyLeft.getKey().getValue());
        input.right = InputConstants.isKeyDown(window, options.keyRight.getKey().getValue());

        input.forwardImpulse = input.up == input.down ? 0.0F : (input.up ? 1.0F : -1.0F);
        input.leftImpulse = input.left == input.right ? 0.0F : (input.left ? 1.0F : -1.0F);

        input.jumping = InputConstants.isKeyDown(window, options.keyJump.getKey().getValue());
        input.shiftKeyDown = InputConstants.isKeyDown(window, options.keyShift.getKey().getValue());
    }

    @SubscribeEvent
    public static void onSelectMusic(SelectMusicEvent event) {
        if (BossMusic.isPlaying()) {
            event.setMusic(null);
            return;
        }

        if (BiomeMusic.isActive()) {
            event.setMusic(null);
        }
    }
}

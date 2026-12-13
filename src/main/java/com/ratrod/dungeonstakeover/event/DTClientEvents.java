package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.camera.ScreenShakeHandler;
import com.ratrod.dungeonstakeover.client.gui.ArtifactWheelScreen;
import com.ratrod.dungeonstakeover.client.misc.SoggySwampDrizzle;
import com.ratrod.dungeonstakeover.client.misc.SoggySwampFog;
import com.ratrod.dungeonstakeover.client.misc.SoggySwampMist;
import com.ratrod.dungeonstakeover.client.renderers.gui.BossbarRenderers;
import com.ratrod.dungeonstakeover.client.sound.BiomeMusic;
import com.ratrod.dungeonstakeover.client.sound.BossMusic;
import com.ratrod.dungeonstakeover.common.item.UniqueItem;
import com.ratrod.dungeonstakeover.registry.DTKeybinds;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.Input;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DungeonsTakeover.MOD_ID, value = Dist.CLIENT)
public class DTClientEvents {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (!(event.getItemStack().getItem() instanceof UniqueItem) || event.getToolTip().isEmpty()) {
            return;
        }

        event.getToolTip().add(1, Component.translatable("tooltip.dungeonstakeover.unique").withStyle(ChatFormatting.GOLD));
    }

    @SubscribeEvent
    public static void onBossBarProgress(CustomizeGuiOverlayEvent.BossEventProgress event) {
        BossbarRenderers.renderBossBar(event);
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
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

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


}

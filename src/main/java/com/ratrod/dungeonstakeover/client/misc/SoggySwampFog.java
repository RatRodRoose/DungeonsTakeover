package com.ratrod.dungeonstakeover.client.misc;

import com.ratrod.dungeonstakeover.registry.DTBiomes;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FogType;
import net.neoforged.neoforge.client.event.ViewportEvent;

public class SoggySwampFog {
    private static float fade;
    private static float previousFade;

    private SoggySwampFog() {
    }

    public static void tick() {
        previousFade = fade;

        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        boolean active = camera != null && camera.getEntity() != null && isEnvironmentValid(camera) && isInBiome(camera);
        fade = Mth.approach(fade, active ? 1.0F : 0.0F, 1.0F / 60.0F);
    }

    public static void modifyFogColor(ViewportEvent.ComputeFogColor event) {
        float strength = currentFade(event.getCamera(), event.getPartialTick());

        if (strength <= 0.0F) {
            return;
        }

        event.setRed(Mth.lerp(0.75F * strength, event.getRed(), 0.36F));
        event.setGreen(Mth.lerp(0.75F * strength, event.getGreen(), 0.47F));
        event.setBlue(Mth.lerp(0.75F * strength, event.getBlue(), 0.32F));
    }

    public static void modifyFogDistance(ViewportEvent.RenderFog event) {
        if (event.getMode() != FogRenderer.FogMode.FOG_TERRAIN) {
            return;
        }

        float strength = currentFade(event.getCamera(), event.getPartialTick());

        if (strength <= 0.0F) {
            return;
        }

        float farScale = Mth.lerp(strength, 1.0F, 0.45F);
        float nearScale = Mth.lerp(strength, 1.0F, 0.15F);

        event.scaleFarPlaneDistance(farScale);
        event.scaleNearPlaneDistance(nearScale);
        event.setNearPlaneDistance(Math.min(event.getNearPlaneDistance(), event.getFarPlaneDistance() * 0.95F));
        event.setCanceled(true);
    }

    private static float currentFade(Camera camera, double partialTick) {
        if (camera == null || camera.getEntity() == null || !isEnvironmentValid(camera)) {
            return 0.0F;
        }

        return Mth.lerp((float) partialTick, previousFade, fade);
    }

    private static boolean isEnvironmentValid(Camera camera) {
        Level level = camera.getEntity().level();
        return level.dimension() == Level.OVERWORLD && camera.getFluidInCamera() == FogType.NONE;
    }

    private static boolean isInBiome(Camera camera) {
        Level level = camera.getEntity().level();
        BlockPos pos = camera.getBlockPosition();

        if (!level.getBiome(pos).is(DTBiomes.SOGGY_SWAMP)) {
            return false;
        }

        int surfaceY = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos).getY();
        return camera.getPosition().y >= surfaceY - 16;
    }
}

package com.ratrod.dungeonstakeover.client.misc;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.registry.DTBiomes;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.LevelData;
import net.minecraftforge.client.event.RenderLevelStageEvent;

public class SoggySwampDrizzle {
    private static final ResourceLocation DRIZZLE_LOCATION = DungeonsTakeover.prefix("textures/environment/drizzle.png");

    private static float fade;
    private static float previousFade;
    private static int rainSoundTime;

    private SoggySwampDrizzle() {
    }

    public static void tick() {
        previousFade = fade;

        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;

        if (player == null || minecraft.isPaused()) {
            return;
        }

        Level level = player.level();
        boolean active = isWeatherClear(level) && isInSoggySwamp(player);
        fade = Mth.approach(fade, active ? 1.0F : 0.0F, 1.0F / 40.0F);

        if (fade > 0.0F) {
            playRainSound(player);
        }
    }

    public static void render(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_WEATHER) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        Level level = minecraft.level;

        if (level == null) {
            return;
        }

        float partialTick = event.getPartialTick();
        float strength = Mth.lerp(partialTick, previousFade, fade);

        if (strength <= 0.0F) {
            return;
        }

        int radius = Minecraft.useFancyGraphics() ? 10 : 5;
        int ticks = event.getRenderTick();
        Camera camera = event.getCamera();
        double camX = camera.getPosition().x;
        double camY = camera.getPosition().y;
        double camZ = camera.getPosition().z;
        int camBlockX = Mth.floor(camX);
        int camBlockY = Mth.floor(camY);
        int camBlockZ = Mth.floor(camZ);

        BufferBuilder buffer = Tesselator.getInstance().getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int quads = 0;

        for (int z = camBlockZ - radius; z <= camBlockZ + radius; z++) {
            for (int x = camBlockX - radius; x <= camBlockX + radius; x++) {
                int localX = x - camBlockX;
                int localZ = z - camBlockZ;
                float length = Mth.sqrt((float) (localX * localX + localZ * localZ));

                if (length <= 0.0F) {
                    continue;
                }

                pos.set(x, camY, z);

                if (!level.getBiome(pos).is(DTBiomes.SOGGY_SWAMP)) {
                    continue;
                }

                int surface = level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
                int bottom = Math.max(camBlockY - radius, surface);
                int top = Math.max(camBlockY + radius, surface);

                if (bottom == top) {
                    continue;
                }

                int lightY = Math.max(surface, camBlockY);
                double sizeX = (double) (-localZ / length) * 0.5;
                double sizeZ = (double) (localX / length) * 0.5;
                RandomSource random = RandomSource.create((long) (x * x * 3121 + x * 45238971 ^ z * z * 418711 + z * 13761));
                int scrollTicks = ticks & 131071;
                int columnHash = x * x * 3121 + x * 45238971 + z * z * 418711 + z * 13761 & 0xFF;
                float speed = 3.0F + random.nextFloat();
                float vOffset = -((float) (scrollTicks + columnHash) + partialTick) / 32.0F * speed % 32.0F;
                double dx = (double) x + 0.5 - camX;
                double dz = (double) z + 0.5 - camZ;
                float distance = (float) Math.sqrt(dx * dx + dz * dz) / (float) radius;
                float alpha = ((1.0F - distance * distance) * 0.5F + 0.5F) * 0.2F * strength;

                pos.set(x, lightY, z);
                int light = LevelRenderer.getLightColor(level, pos);

                buffer.vertex((float) ((double) x - camX - sizeX + 0.5), (float) ((double) top - camY), (float) ((double) z - camZ - sizeZ + 0.5))
                        .uv(0.0F, (float) bottom * 0.25F + vOffset)
                        .color(1.0F, 1.0F, 1.0F, alpha)
                        .uv2(light)
                        .endVertex();
                buffer.vertex((float) ((double) x - camX + sizeX + 0.5), (float) ((double) top - camY), (float) ((double) z - camZ + sizeZ + 0.5))
                        .uv(1.0F, (float) bottom * 0.25F + vOffset)
                        .color(1.0F, 1.0F, 1.0F, alpha)
                        .uv2(light)
                        .endVertex();
                buffer.vertex((float) ((double) x - camX + sizeX + 0.5), (float) ((double) bottom - camY), (float) ((double) z - camZ + sizeZ + 0.5))
                        .uv(1.0F, (float) top * 0.25F + vOffset)
                        .color(1.0F, 1.0F, 1.0F, alpha)
                        .uv2(light)
                        .endVertex();
                buffer.vertex((float) ((double) x - camX - sizeX + 0.5), (float) ((double) bottom - camY), (float) ((double) z - camZ - sizeZ + 0.5))
                        .uv(0.0F, (float) top * 0.25F + vOffset)
                        .color(1.0F, 1.0F, 1.0F, alpha)
                        .uv2(light)
                        .endVertex();
                quads++;
            }
        }

        if (quads == 0) {
            buffer.end().release();
            return;
        }

        LightTexture lightTexture = minecraft.gameRenderer.lightTexture();
        lightTexture.turnOnLightLayer();
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Minecraft.useShaderTransparency());
        RenderSystem.setShader(GameRenderer::getParticleShader);
        RenderSystem.setShaderTexture(0, DRIZZLE_LOCATION);
        BufferUploader.drawWithShader(buffer.end());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        lightTexture.turnOffLightLayer();
    }

    private static boolean isWeatherClear(Level level) {
        LevelData data = level.getLevelData();
        return !data.isRaining() && !data.isThundering();
    }

    private static boolean isInSoggySwamp(LocalPlayer player) {
        Level level = player.level();
        return level.dimension() == Level.OVERWORLD && BiomePresence.isIn(level, player.blockPosition(), DTBiomes.SOGGY_SWAMP);
    }

    private static void playRainSound(LocalPlayer player) {
        Level level = player.level();
        RandomSource random = RandomSource.create(level.getGameTime() * 312987231L);
        BlockPos origin = player.blockPosition();
        BlockPos rainPos = null;

        for (int i = 0; i < 10; i++) {
            int dx = random.nextInt(21) - 10;
            int dz = random.nextInt(21) - 10;
            BlockPos height = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, origin.offset(dx, 0, dz));

            if (height.getY() > level.getMinBuildHeight() && height.getY() <= origin.getY() + 10 && height.getY() >= origin.getY() - 10) {
                rainPos = height.below();
                break;
            }
        }

        if (rainPos == null || random.nextInt(3) >= rainSoundTime++) {
            return;
        }

        rainSoundTime = 0;
        float volume = 0.06F * fade;

        if (rainPos.getY() > origin.getY() + 1 && level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, origin).getY() > origin.getY()) {
            level.playLocalSound(rainPos, SoundEvents.WEATHER_RAIN_ABOVE, SoundSource.WEATHER, volume * 0.5F, 0.5F, false);
        } else {
            level.playLocalSound(rainPos, SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, volume, 1.0F, false);
        }
    }
}

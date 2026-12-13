package com.ratrod.dungeonstakeover.client.textures;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.SpriteTicker;
import net.minecraft.client.renderer.texture.Tickable;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceMetadata;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

public class AnimatedTexture extends AbstractTexture implements Tickable {
    private final ResourceLocation location;

    @Nullable
    private SpriteContents contents;
    @Nullable
    private SpriteTicker ticker;

    public AnimatedTexture(ResourceLocation pLocation) {
        this.location = pLocation;
    }

    @Override
    public void load(ResourceManager pResourceManager) throws IOException {
        Resource resource = pResourceManager.getResourceOrThrow(this.location);

        ResourceMetadata metadata;
        try {
            metadata = resource.metadata().copySections(Set.of(AnimationMetadataSection.SERIALIZER));
        } catch (RuntimeException runtimeException) {
            throw new IOException("Animated texture failed to parse " + this.location, runtimeException);
        }

        NativeImage image;
        try (InputStream inputStream = resource.open()) {
            image = NativeImage.read(inputStream);
        }

        AnimationMetadataSection animation = metadata.getSection(AnimationMetadataSection.SERIALIZER).orElse(AnimationMetadataSection.EMPTY);
        FrameSize frameSize = animation.calculateFrameSize(image.getWidth(), image.getHeight());

        SpriteContents contents = new SpriteContents(this.location, frameSize, image, metadata);

        if (RenderSystem.isOnRenderThreadOrInit()) {
            this.apply(contents);
        } else {
            RenderSystem.recordRenderCall(() -> this.apply(contents));
        }
    }

    private void apply(SpriteContents pContents) {
        this.closeContents();

        this.contents = pContents;
        TextureUtil.prepareImage(this.getId(), 0, pContents.width(), pContents.height());
        pContents.uploadFirstFrame(0, 0);
        this.ticker = pContents.createTicker();
    }

    @Override
    public void tick() {
        if (this.ticker == null) {
            return;
        }

        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(this::tickAndUpload);
        } else {
            this.tickAndUpload();
        }
    }

    private void tickAndUpload() {
        if (this.ticker != null) {
            this.bind();

            if (this.contents != null) {
                SpriteActivationCompat.markActive(this.contents);
            }

            this.ticker.tickAndUpload(0, 0);
        }
    }

    @Override
    public void close() {
        this.closeContents();
    }

    private void closeContents() {
        if (this.ticker != null) {
            this.ticker.close();
            this.ticker = null;
        }

        if (this.contents != null) {
            this.contents.close();
            this.contents = null;
        }
    }
}

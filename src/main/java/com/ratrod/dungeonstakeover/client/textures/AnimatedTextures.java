package com.ratrod.dungeonstakeover.client.textures;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;

public final class AnimatedTextures {
    private AnimatedTextures() {
    }

    public static void register(ResourceLocation pLocation) {
        TextureManager textureManager = Minecraft.getInstance().getTextureManager();
        AbstractTexture existing = textureManager.getTexture(pLocation, null);

        if (existing == null || existing instanceof SimpleTexture) {
            textureManager.register(pLocation, new AnimatedTexture(pLocation));
        }
    }
}

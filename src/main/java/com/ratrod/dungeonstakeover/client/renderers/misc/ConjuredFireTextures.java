package com.ratrod.dungeonstakeover.client.renderers.misc;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import net.minecraft.resources.ResourceLocation;

public class ConjuredFireTextures {
    public static final ResourceLocation TEXTURE = location("purple_fire.png");

    public static ResourceLocation location(String path) {
        return DungeonsTakeover.prefix("textures/entity/projectile/conjured_fire/" + path);
    }
}

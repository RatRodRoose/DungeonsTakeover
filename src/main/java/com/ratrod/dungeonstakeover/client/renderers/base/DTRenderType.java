package com.ratrod.dungeonstakeover.client.renderers.base;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Function;

public final class DTRenderType extends RenderStateShard {
    private static final Function<ResourceLocation, RenderType> FIRE = Util.memoize(DTRenderType::createFire);
    private static final Function<ResourceLocation, RenderType> GLOW = Util.memoize(DTRenderType::createGlow);

    private DTRenderType() {
        super("dungeonstakeover_render_type", null, null);
    }

    public static RenderType fire(ResourceLocation pLocation) {
        return FIRE.apply(pLocation);
    }

    public static RenderType glow(ResourceLocation pLocation) {
        return GLOW.apply(pLocation);
    }

    private static RenderType createFire(ResourceLocation pLocation) {
        return RenderType.entityCutoutNoCull(pLocation);
    }

    private static RenderType createGlow(ResourceLocation pLocation) {
        return RenderType.create("dungeonstakeover_glow", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, false,
                CompositeState.builder()
                        .setShaderState(RENDERTYPE_ENTITY_TRANSLUCENT_EMISSIVE_SHADER)
                        .setTextureState(new TextureStateShard(pLocation, false, false))
                        .setTransparencyState(ADDITIVE_TRANSPARENCY)
                        .setCullState(NO_CULL)
                        .setOverlayState(OVERLAY)
                        .setWriteMaskState(COLOR_WRITE)
                        .createCompositeState(false));
    }
}

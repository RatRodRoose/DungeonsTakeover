package com.ratrod.dungeonstakeover.client.textures;

import net.minecraft.client.renderer.texture.SpriteContents;

import java.lang.reflect.Method;
import java.util.List;

public final class SpriteActivationCompat {
    private static final List<String> EXTENSION_CLASSES = List.of(
            "net.caffeinemc.mods.sodium.client.render.texture.SpriteContentsExtension",
            "org.embeddedt.embeddium.impl.render.texture.SpriteContentsExtended"
    );

    private static final Method SET_ACTIVE = resolveSetActive();

    private SpriteActivationCompat() {
    }

    private static Method resolveSetActive() {
        for (String className : EXTENSION_CLASSES) {
            try {
                Class<?> extension = Class.forName(className);

                if (!extension.isAssignableFrom(SpriteContents.class)) {
                    continue;
                }

                return extension.getMethod("sodium$setActive", boolean.class);
            } catch (ReflectiveOperationException ignored) {}
        }

        return null;
    }

    public static void markActive(SpriteContents pContents) {
        if (SET_ACTIVE == null) {
            return;
        }

        try {
            SET_ACTIVE.invoke(pContents, true);
        } catch (ReflectiveOperationException ignored) {
        }
    }
}

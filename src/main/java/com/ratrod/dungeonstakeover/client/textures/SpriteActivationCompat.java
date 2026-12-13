package com.ratrod.dungeonstakeover.client.textures;

import net.minecraft.client.renderer.texture.SpriteContents;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

public final class SpriteActivationCompat {
    @Nullable
    private static Method setActive;

    private SpriteActivationCompat() {
    }

    private static @Nullable Method resolveSetActive() {
        for (Class<?> extension : SpriteContents.class.getInterfaces()) {
            for (Method method : extension.getMethods()) {
                if (method.getParameterCount() == 1 && method.getParameterTypes()[0] == boolean.class && method.getName().endsWith("$setActive")) {
                    return method;
                }
            }
        }

        return null;
    }

    public static void markActive(SpriteContents pContents) {
        Method method = setActive;

        if (method == null) {
            method = resolveSetActive();

            if (method == null) {
                return;
            }

            setActive = method;
        }

        try {
            method.invoke(pContents, true);
        } catch (ReflectiveOperationException | IllegalArgumentException ignored) {
        }
    }
}

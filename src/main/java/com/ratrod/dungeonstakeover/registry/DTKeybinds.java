package com.ratrod.dungeonstakeover.registry;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class DTKeybinds {
    public static final KeyMapping ARTIFACT_MENU = new KeyMapping("key.dungeonstakeover.artifact_menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.dungeonstakeover");

    private DTKeybinds() { }
}

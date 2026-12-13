package com.ratrod.dungeonstakeover.common.inventory;

import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ArtifactSlot extends Slot {
    private static boolean expanded = false;

    public ArtifactSlot(Container pContainer, int pSlot, int pX, int pY) {
        super(pContainer, pSlot, pX, pY);
    }

    @Override
    public boolean mayPlace(ItemStack pStack) {
        return pStack.getItem() instanceof ArtifactItem;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean isActive() {
        return expanded;
    }

    public static boolean isExpanded() {
        return expanded;
    }

    public static void setExpanded(boolean pExpanded) {
        expanded = pExpanded;
    }
}

package com.ratrod.dungeonstakeover.common.inventory;

import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.common.player.ArtifactData;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class ArtifactContainer implements Container {
    private final Player player;

    public ArtifactContainer(Player pPlayer) {
        this.player = pPlayer;
    }

    private ArtifactData data() {
        return this.player.getData(DTAttachments.ARTIFACT_DATA);
    }

    @Override
    public int getContainerSize() {
        return 3;
    }

    @Override
    public boolean isEmpty() {
        return this.data().isEmpty();
    }

    @Override
    public ItemStack getItem(int pSlot) {
        return this.data().getItem(pSlot);
    }

    @Override
    public ItemStack removeItem(int pSlot, int pAmount) {
        return this.data().removeItem(pSlot, pAmount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int pSlot) {
        return this.data().removeItemNoUpdate(pSlot);
    }

    @Override
    public void setItem(int pSlot, ItemStack pStack) {
        this.data().setItem(pSlot, pStack);
    }

    @Override
    public int getMaxStackSize() {
        return this.data().getMaxStackSize();
    }

    @Override
    public void setChanged() {
        this.data().setChanged();
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return true;
    }

    @Override
    public boolean canPlaceItem(int pSlot, ItemStack pStack) {
        return pStack.getItem() instanceof ArtifactItem;
    }

    @Override
    public void clearContent() {
        this.data().clearContent();
    }
}

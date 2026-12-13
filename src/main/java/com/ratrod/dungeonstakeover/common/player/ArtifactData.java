package com.ratrod.dungeonstakeover.common.player;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.INBTSerializable;

public class ArtifactData implements Container, INBTSerializable<CompoundTag> {
    public static final ResourceLocation SOUL_GATHERING_MODIFIER = DungeonsTakeover.prefix("soul_gathering");

    private final NonNullList<ItemStack> items = NonNullList.withSize(3, ItemStack.EMPTY);

    @Override
    public int getContainerSize() {
        return 3;
    }

    @Override
    public boolean isEmpty() {
        return this.items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int pSlot) {
        return this.items.get(pSlot);
    }

    @Override
    public ItemStack removeItem(int pSlot, int pAmount) {
        ItemStack stack = ContainerHelper.removeItem(this.items, pSlot, pAmount);

        if (!stack.isEmpty()) {
            this.setChanged();
        }

        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int pSlot) {
        return ContainerHelper.takeItem(this.items, pSlot);
    }

    @Override
    public void setItem(int pSlot, ItemStack pStack) {
        this.items.set(pSlot, pStack);
        this.setChanged();
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public void setChanged() {

    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return true;
    }

    public void updateSoulGathering(Player pPlayer) {
        AttributeInstance attribute = pPlayer.getAttribute(DTAttributes.SOUL_GATHERING);

        if (attribute == null) {
            return;
        }

        int bonus = 0;

        for (ItemStack stack : this.items) {
            if (stack.getItem() instanceof ArtifactItem artifact) {
                bonus += artifact.getSoulGatheringBonus();
            }
        }

        AttributeModifier modifier = attribute.getModifier(SOUL_GATHERING_MODIFIER);

        if (modifier != null && modifier.amount() == bonus) {
            return;
        }

        attribute.removeModifier(SOUL_GATHERING_MODIFIER);

        if (bonus > 0) {
            attribute.addTransientModifier(new AttributeModifier(SOUL_GATHERING_MODIFIER, bonus, AttributeModifier.Operation.ADD_VALUE));
        }
    }

    @Override
    public boolean canPlaceItem(int pSlot, ItemStack pStack) {
        return pStack.getItem() instanceof ArtifactItem;
    }

    @Override
    public void clearContent() {
        this.items.clear();
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider pProvider) {
        CompoundTag tag = new CompoundTag();
        ContainerHelper.saveAllItems(tag, this.items, pProvider);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider pProvider, CompoundTag pTag) {
        ContainerHelper.loadAllItems(pTag, this.items, pProvider);
    }
}

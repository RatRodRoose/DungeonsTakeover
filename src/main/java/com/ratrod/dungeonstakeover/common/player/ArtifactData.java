package com.ratrod.dungeonstakeover.common.player;

import com.mojang.serialization.Codec;
import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.INBTSerializable;

import java.util.UUID;

public class ArtifactData implements Container, INBTSerializable<CompoundTag> {
    public static final UUID SOUL_GATHERING_MODIFIER = UUID.fromString("6b1f2c74-8f9d-4a1e-9c3b-7d2e5a0f4b18");

    public static final Codec<ArtifactData> CODEC = CompoundTag.CODEC.xmap(
            tag -> {
                ArtifactData data = new ArtifactData();
                data.deserializeNBT(tag);
                return data;
            },
            ArtifactData::serializeNBT
    );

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
        AttributeInstance attribute = pPlayer.getAttribute(DTAttributes.SOUL_GATHERING.value());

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

        if (modifier != null && modifier.getAmount() == bonus) {
            return;
        }

        attribute.removeModifier(SOUL_GATHERING_MODIFIER);

        if (bonus > 0) {
            attribute.addTransientModifier(new AttributeModifier(SOUL_GATHERING_MODIFIER, "dungeonstakeover:soul_gathering", bonus, AttributeModifier.Operation.ADDITION));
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
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        ContainerHelper.saveAllItems(tag, this.items);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag pTag) {
        ContainerHelper.loadAllItems(pTag, this.items);
    }
}

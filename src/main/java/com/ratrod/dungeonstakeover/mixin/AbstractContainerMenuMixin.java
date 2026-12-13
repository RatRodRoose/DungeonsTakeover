package com.ratrod.dungeonstakeover.mixin;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerMenu.class)
public interface AbstractContainerMenuMixin {
    @Invoker("addSlot")
    Slot dungeonstakeover$addSlot(Slot pSlot);

    @Invoker("moveItemStackTo")
    boolean dungeonstakeover$moveItemStackTo(ItemStack pStack, int pStartIndex, int pEndIndex, boolean pReverseDirection);
}

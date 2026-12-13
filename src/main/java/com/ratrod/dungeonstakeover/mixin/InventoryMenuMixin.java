package com.ratrod.dungeonstakeover.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ratrod.dungeonstakeover.common.inventory.ArtifactContainer;
import com.ratrod.dungeonstakeover.common.inventory.ArtifactSlot;
import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.util.ArtifactUtil;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryMenu.class)
public class InventoryMenuMixin {
    @ModifyReturnValue(method = "isHotbarSlot", at = @At("RETURN"))
    private static boolean dungeonstakeover$includeArtifactSlots(boolean pOriginal, int pIndex) {
        return pOriginal || (pIndex >= InventoryMenu.SHIELD_SLOT + 1 && pIndex < InventoryMenu.SHIELD_SLOT + 4);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void dungeonstakeover$addArtifactSlots(Inventory pPlayerInventory, boolean pActive, Player pOwner, CallbackInfo pCallbackInfo) {
        ArtifactUtil.getArtifactData(pOwner);
        ArtifactContainer container = new ArtifactContainer(pOwner);
        AbstractContainerMenuMixin invoker = (AbstractContainerMenuMixin) this;

        for (int i = 0; i < 3; i++) {
            invoker.dungeonstakeover$addSlot(new ArtifactSlot(container, i, 98 + i * 18, 62));
        }
    }

    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    private void dungeonstakeover$quickMoveArtifact(Player pPlayer, int pIndex, CallbackInfoReturnable<ItemStack> pCallbackInfo) {
        if (pIndex >= InventoryMenu.SHIELD_SLOT + 1 && pIndex < InventoryMenu.SHIELD_SLOT + 4) {
            return;
        }

        Slot slot = ((InventoryMenu) (Object) this).getSlot(pIndex);

        if (!slot.hasItem() || !(slot.getItem().getItem() instanceof ArtifactItem)) {
            return;
        }

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        if (!((AbstractContainerMenuMixin) this).dungeonstakeover$moveItemStackTo(stack, InventoryMenu.SHIELD_SLOT + 1, InventoryMenu.SHIELD_SLOT + 4, false)) {
            return;
        }

        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        pCallbackInfo.setReturnValue(original);
    }
}

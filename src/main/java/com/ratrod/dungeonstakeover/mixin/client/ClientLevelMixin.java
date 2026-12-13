package com.ratrod.dungeonstakeover.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ratrod.dungeonstakeover.registry.DTBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientLevel.class)
public class ClientLevelMixin {

    @ModifyReturnValue(method = "getMarkerParticleTarget", at = @At("RETURN"))
    private @Nullable Block dungeonstakeover$addSummonerMarkerTarget(@Nullable Block original) {
        if (original != null) {
            return original;
        }

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.gameMode == null || minecraft.gameMode.getPlayerMode() != GameType.CREATIVE) {
            return null;
        }

        Player player = minecraft.player;

        if (player == null) {
            return null;
        }

        Block block = dungeonstakeover$getSummonerBlock(player.getMainHandItem());

        if (block == null) {
            block = dungeonstakeover$getSummonerBlock(player.getOffhandItem());
        }

        return block;
    }

    @Unique
    private static @Nullable Block dungeonstakeover$getSummonerBlock(ItemStack stack) {
        if (!(stack.getItem() instanceof BlockItem blockItem)) {
            return null;
        }

        Block block = blockItem.getBlock();

        return block == DTBlocks.BOSS_SUMMONER.value() || block == DTBlocks.MOB_SUMMONER.value() ? block : null;
    }
}
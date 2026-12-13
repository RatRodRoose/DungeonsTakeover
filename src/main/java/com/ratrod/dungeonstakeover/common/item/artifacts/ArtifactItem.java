package com.ratrod.dungeonstakeover.common.item.artifacts;

import com.ratrod.dungeonstakeover.util.SoulUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public abstract class ArtifactItem extends Item {
    public ArtifactItem(Properties pProperties) {
        super(pProperties);
    }

    public abstract int getCooldownTicks();

    public abstract int getSoulCost();

    public abstract Component getDescription();

    protected abstract void activate(Level pLevel, Player pPlayer, ItemStack pStack);

    public int getSoulGatheringBonus() {
        return 0;
    }

    public boolean canActivate(Player pPlayer) {
        return !pPlayer.getCooldowns().isOnCooldown(this) && (pPlayer.isCreative() || SoulUtil.hasSouls(pPlayer, this.getSoulCost()));
    }

    public void cast(Level pLevel, Player pPlayer, ItemStack pStack) {
        pPlayer.getCooldowns().addCooldown(this, this.getCooldownTicks());
        pPlayer.awardStat(Stats.ITEM_USED.get(this));

        if (!pLevel.isClientSide) {
            if (!pPlayer.isCreative()) {
                SoulUtil.spendSouls(pPlayer, this.getSoulCost());
            }

            this.activate(pLevel, pPlayer, pStack);
        }
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
        pTooltipComponents.add(Component.translatable("tooltip.dungeonstakeover.artifact.cooldown", this.getCooldownTicks() / 20).withStyle(ChatFormatting.GRAY));
        if (this.getSoulCost() > 0) {
            pTooltipComponents.add(Component.translatable("tooltip.dungeonstakeover.artifact.soul_cost", this.getSoulCost()).withStyle(ChatFormatting.AQUA));
        }
        if (this.getSoulGatheringBonus() > 0) {
            pTooltipComponents.add(Component.translatable("tooltip.dungeonstakeover.artifact.soul_gathering", this.getSoulGatheringBonus()).withStyle(ChatFormatting.AQUA));
        }
        if (Screen.hasShiftDown()) {
            pTooltipComponents.add(this.getDescription().copy().withStyle(ChatFormatting.GRAY));
        } else {
            pTooltipComponents.add(Component.translatable("tooltip.dungeonstakeover.artifact.description_hint").withStyle(ChatFormatting.DARK_GRAY));
        }
    }
}

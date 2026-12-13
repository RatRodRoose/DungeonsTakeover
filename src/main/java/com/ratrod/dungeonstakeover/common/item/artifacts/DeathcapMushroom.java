package com.ratrod.dungeonstakeover.common.item.artifacts;

import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTMobEffects;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DeathcapMushroom extends ArtifactItem {
    public DeathcapMushroom(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public int getCooldownTicks() {
        return DTConfigManager.COMMON.deathcapCooldownTicks.get();
    }

    @Override
    public int getSoulCost() {
        return DTConfigManager.COMMON.deathcapSoulCost.get();
    }

    @Override
    public int getSoulGatheringBonus() {
        return DTConfigManager.COMMON.deathcapSoulGathering.get();
    }

    @Override
    public Component getDescription() {
        return Component.translatable("tooltip.dungeonstakeover.artifact.deathcap_mushroom.description");
    }

    @Override
    protected void activate(Level pLevel, Player pPlayer, ItemStack pStack) {
        pPlayer.addEffect(new MobEffectInstance(DTMobEffects.MUSHROOMIZED.value(), DTConfigManager.COMMON.deathcapEffectDurationTicks.get(), 0, false, false, true));
    }
}

package com.ratrod.dungeonstakeover.common.item.artifacts;

import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SoulHealer extends ArtifactItem {
    public SoulHealer(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public int getCooldownTicks() {
        return DTConfigManager.COMMON.soulHealerCooldownTicks.get();
    }

    @Override
    public int getSoulCost() {
        return DTConfigManager.COMMON.soulHealerSoulCost.get();
    }

    @Override
    public int getSoulGatheringBonus() {
        return DTConfigManager.COMMON.soulHealerSoulGathering.get();
    }

    @Override
    public Component getDescription() {
        return Component.translatable("tooltip.dungeonstakeover.artifact.soul_healer.description");
    }

    @Override
    protected void activate(Level pLevel, Player pPlayer, ItemStack pStack) {
        pPlayer.heal(DTConfigManager.COMMON.soulHealerHealAmount.get().floatValue());
        if (!pPlayer.level().isClientSide) {
            AAALevel.addParticle(pPlayer.level(), DTEffeks.SOUL_HEALER_HEAL.clone().bindOnEntity(pPlayer).scale(2));
            AAALevel.addParticle(pPlayer.level(), DTEffeks.SOUL_HEALER_AURA.clone().scale(2));
            pLevel.playSound(null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), DTSoundEvents.SOUL_HEALER_USE.value(), SoundSource.PLAYERS, 7.0F, (1.0F + (pLevel.getRandom().nextFloat() - pLevel.getRandom().nextFloat()) * 0.2F) * 0.7F);

        }
    }
}

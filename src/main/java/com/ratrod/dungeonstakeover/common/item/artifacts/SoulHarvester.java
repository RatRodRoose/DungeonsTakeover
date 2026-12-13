package com.ratrod.dungeonstakeover.common.item.artifacts;

import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.network.s2c.CameraShakePacket;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTSoundEvents;
import com.ratrod.dungeonstakeover.util.MinionUtil;
import mod.chloeprime.aaaparticles.api.common.AAALevel;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SoulHarvester extends ArtifactItem {
    public SoulHarvester(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public int getCooldownTicks() {
        return DTConfigManager.COMMON.soulHarvesterCooldownTicks.get();
    }

    @Override
    public int getSoulCost() {
        return DTConfigManager.COMMON.soulHarvesterSoulCost.get();
    }

    @Override
    public int getSoulGatheringBonus() {
        return DTConfigManager.COMMON.soulHarvesterSoulGathering.get();
    }

    @Override
    public Component getDescription() {
        return Component.translatable("tooltip.dungeonstakeover.artifact.soul_harvester.description");
    }

    @Override
    protected void activate(Level pLevel, Player pPlayer, ItemStack pStack) {
        AAALevel.addParticle(pLevel, DTEffeks.SOUL_HARVESTER_EXPLOSION.clone().scale(0.75F).position(pPlayer.position().add(0.0D, 1.0D, 0.0D)));

        double radius = DTConfigManager.COMMON.soulHarvesterRadius.get();
        double radiusSqr = radius * radius;
        float damage = DTConfigManager.COMMON.soulHarvesterDamage.get().floatValue();

        for (LivingEntity target : pLevel.getEntitiesOfClass(LivingEntity.class, pPlayer.getBoundingBox().inflate(radius))) {
            if (target == pPlayer || target.distanceToSqr(pPlayer) > radiusSqr || MinionUtil.isAllyOf(pPlayer, target)) {
                continue;
            }

            target.invulnerableTime = 0;
            target.hurt(pLevel.damageSources().explosion(pPlayer, pPlayer), damage);
        }

        for (ServerPlayer target : pLevel.getEntitiesOfClass(ServerPlayer.class, pPlayer.getBoundingBox().inflate(16.0D))) {
            DTNetwork.sendToPlayer(target, new CameraShakePacket(1.5F, 10, 25.0F));
        }

        pLevel.playSound(null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), DTSoundEvents.SOUL_HARVESTER_VOICE.value(), SoundSource.PLAYERS, 4.0F, (1.0F + (pLevel.getRandom().nextFloat() - pLevel.getRandom().nextFloat()) * 0.2F) * 0.7F);
        pLevel.playSound(null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), DTSoundEvents.SOUL_HARVESTER_EXPLOSION.value(), SoundSource.PLAYERS, 4.0F, (1.0F + (pLevel.getRandom().nextFloat() - pLevel.getRandom().nextFloat()) * 0.2F) * 0.7F);

    }
}

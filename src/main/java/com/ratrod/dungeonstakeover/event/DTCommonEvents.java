package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.entities.DTEntity;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import com.ratrod.dungeonstakeover.registry.DTItems;
import com.ratrod.dungeonstakeover.util.SoulUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = DungeonsTakeover.MOD_ID)
public class DTCommonEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(DTEntityTypes.CONJURED_SLIME.get(), ConjuredSlime.createAttributes().build());
        event.put(DTEntityTypes.CORRUPTED_CAULDRON.get(), CorruptedCauldron.createAttributes().build());
    }

    @SubscribeEvent
    public static void modifyAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, DTAttributes.SOUL_GATHERING);
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.getData(DTAttachments.ARTIFACT_DATA).updateSoulGathering(player);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        LivingEntity killed = event.getEntity();

        if (killed instanceof Player) {
            return;
        }

        if (event.getSource().getEntity() instanceof ServerPlayer player) {
            int souls = SoulUtil.getSoulGathering(player);

            if (souls > 0) {
                SoulUtil.addSouls(player, souls);
            }
        }
    }

    @SubscribeEvent
    public static void capMaceDamage(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof DTEntity<?> dtEntity)) {
            return;
        }

        ItemStack weapon = event.getSource().getWeaponItem();

        if (weapon == null || !(weapon.getItem() instanceof MaceItem)) {
            return;
        }

        float maceDamageCap = dtEntity.maceDamageCap();

        if (event.getAmount() > maceDamageCap) {
            event.setAmount(maceDamageCap);
        }
    }

    @SubscribeEvent
    public static void ignoreInvulnerabilityFrames(LivingIncomingDamageEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof AbstractArrow arrow)) {
            return;
        }

        ItemStack weapon = arrow.getWeaponItem();

        if (weapon != null && weapon.is(DTItems.SCATTER_CROSSBOW.get())) {
            event.getEntity().invulnerableTime = 0;
        }
    }

    
}

package com.ratrod.dungeonstakeover.event;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.entities.DTEntity;
import com.ratrod.dungeonstakeover.common.entities.boss.CorruptedCauldron;
import com.ratrod.dungeonstakeover.common.entities.hostile.ConjuredSlime;
import com.ratrod.dungeonstakeover.config.DTConfigManager;
import com.ratrod.dungeonstakeover.registry.DTItems;
import com.ratrod.dungeonstakeover.util.ArtifactUtil;
import com.ratrod.dungeonstakeover.util.SoulUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DungeonsTakeover.MOD_ID)
public class DTCommonEvents {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (event.player instanceof ServerPlayer player) {
            ArtifactUtil.getArtifactData(player).updateSoulGathering(player);
        }
    }

    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }

        if (event.getEntity() instanceof CorruptedCauldron cauldron) {
            applyAttribute(cauldron, Attributes.MAX_HEALTH, DTConfigManager.COMMON.corruptedCauldronMaxHealth.get());
            applyAttribute(cauldron, Attributes.ATTACK_DAMAGE, DTConfigManager.COMMON.corruptedCauldronAttackDamage.get());
            applyAttribute(cauldron, Attributes.ARMOR, DTConfigManager.COMMON.corruptedCauldronArmor.get());
            applyAttribute(cauldron, Attributes.FOLLOW_RANGE, DTConfigManager.COMMON.corruptedCauldronFollowRange.get());

            if (!event.loadedFromDisk()) {
                cauldron.setHealth(cauldron.getMaxHealth());
            }
        } else if (event.getEntity() instanceof ConjuredSlime slime) {
            applyAttribute(slime, Attributes.MAX_HEALTH, DTConfigManager.COMMON.conjuredSlimeMaxHealth.get());
            applyAttribute(slime, Attributes.ATTACK_DAMAGE, DTConfigManager.COMMON.conjuredSlimeAttackDamage.get());
            applyAttribute(slime, Attributes.KNOCKBACK_RESISTANCE, DTConfigManager.COMMON.conjuredSlimeKnockbackResistance.get());
            applyAttribute(slime, Attributes.FOLLOW_RANGE, DTConfigManager.COMMON.conjuredSlimeFollowRange.get());

            if (!event.loadedFromDisk()) {
                slime.setHealth(slime.getMaxHealth());
            }
        }
    }

    private static void applyAttribute(LivingEntity pEntity, Attribute pAttribute, double pValue) {
        AttributeInstance instance = pEntity.getAttribute(pAttribute);

        if (instance != null) {
            instance.setBaseValue(pValue);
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
    public static void capMaceDamage(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof DTEntity<?> dtEntity)) {
            return;
        }

        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) {
            return;
        }

        ItemStack weapon = attacker.getMainHandItem();

        if (!isMace(weapon)) {
            return;
        }

        float maceDamageCap = dtEntity.maceDamageCap();

        if (event.getAmount() > maceDamageCap) {
            event.setAmount(maceDamageCap);
        }
    }

    @SubscribeEvent
    public static void ignoreInvulnerabilityFrames(LivingDamageEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof AbstractArrow arrow)) {
            return;
        }

        if (arrow.getOwner() instanceof LivingEntity shooter && shooter.getMainHandItem().is(DTItems.SCATTER_CROSSBOW.value())) {
            event.getEntity().invulnerableTime = 0;
        }
    }

    private static boolean isMace(ItemStack pStack) {
        return new ResourceLocation("minecraft", "mace").equals(ForgeRegistries.ITEMS.getKey(pStack.getItem()));
    }
}

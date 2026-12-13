package com.ratrod.dungeonstakeover.common.item.weapons;

import com.ratrod.dungeonstakeover.config.DTConfigManager;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class ScatterCrossbowItem extends CrossbowItem {
    public ScatterCrossbowItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack stack = pPlayer.getItemInHand(pHand);

        if (isCharged(stack)) {
            if (!pLevel.isClientSide) {
                this.shootAll(pLevel, pPlayer, pHand, stack);
            }

            return InteractionResultHolder.consume(stack);
        }

        return super.use(pLevel, pPlayer, pHand);
    }

    @Override
    public void releaseUsing(ItemStack pStack, Level pLevel, LivingEntity pEntity, int pTimeLeft) {
        int usedTicks = this.getUseDuration(pStack) - pTimeLeft;
        float power = Math.min((float) usedTicks / (float) getChargeDuration(pStack), 1.0F);

        if (power < 1.0F || isCharged(pStack)) {
            return;
        }

        int multishot = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.MULTISHOT, pStack) > 0 ? 2 : 0;
        List<ItemStack> projectiles = loadProjectiles(pEntity, pStack, 3 + multishot);

        if (projectiles.isEmpty()) {
            return;
        }

        storeChargedProjectiles(pStack, projectiles);
        pLevel.playSound(null, pEntity.getX(), pEntity.getY(), pEntity.getZ(), SoundEvents.CROSSBOW_LOADING_END, pEntity.getSoundSource(), 1.0F, 1.0F / (pLevel.getRandom().nextFloat() * 0.5F + 1.0F) + 0.2F);
    }

    private static List<ItemStack> loadProjectiles(LivingEntity pShooter, ItemStack pWeapon, int pCount) {
        ItemStack source = pShooter.getProjectile(pWeapon);

        if (source.isEmpty()) {
            return List.of();
        }

        boolean instabuild = pShooter instanceof Player player && player.getAbilities().instabuild;
        ItemStack loaded = instabuild ? new ItemStack(source.getItem()) : source.split(1);

        if (loaded.isEmpty()) {
            return List.of();
        }

        List<ItemStack> projectiles = new ArrayList<>(pCount);
        projectiles.add(loaded);

        for (int i = 1; i < pCount; i++) {
            projectiles.add(loaded.copy());
        }

        return projectiles;
    }

    private void shootAll(Level pLevel, LivingEntity pShooter, InteractionHand pHand, ItemStack pWeapon) {
        List<ItemStack> projectiles = getChargedProjectiles(pWeapon);

        if (projectiles.isEmpty()) {
            clearChargedProjectiles(pWeapon);
            return;
        }

        float power = containsChargedProjectile(pWeapon, Items.FIREWORK_ROCKET) ? 1.6F : DTConfigManager.COMMON.scatterCrossbowArrowPower.get().floatValue();
        boolean instabuild = pShooter instanceof Player player && player.getAbilities().instabuild;
        int piercing = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.PIERCING, pWeapon);
        float step = 5.0F;
        float base = (float) ((projectiles.size() - 1) % 2) * step / 2.0F;
        float direction = 1.0F;

        for (int i = 0; i < projectiles.size(); i++) {
            ItemStack ammo = projectiles.get(i);

            if (ammo.isEmpty()) {
                continue;
            }

            float angle = base + direction * (float) ((i + 1) / 2) * step;
            direction = -direction;

            AbstractArrow arrow = createArrow(pLevel, pShooter, ammo, piercing);

            if (i > 0) {
                arrow.setBaseDamage(arrow.getBaseDamage() * DTConfigManager.COMMON.scatterCrossbowMultiHitDamageMultiplier.get());
            }

            if (instabuild || angle != 0.0F) {
                arrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
            }

            Vec3 up = pShooter.getUpVector(1.0F);
            Quaternionf rotation = new Quaternionf().setAngleAxis(angle * Mth.DEG_TO_RAD, up.x, up.y, up.z);
            Vector3f shot = pShooter.getViewVector(1.0F).toVector3f().rotate(rotation);
            arrow.shoot(shot.x(), shot.y(), shot.z(), power, 0.0F);
            pLevel.addFreshEntity(arrow);
            pWeapon.hurtAndBreak(ammo.is(Items.FIREWORK_ROCKET) ? 3 : 1, pShooter, entity -> entity.broadcastBreakEvent(pHand));

            if (pWeapon.isEmpty()) {
                break;
            }
        }

        clearChargedProjectiles(pWeapon);
    }

    private static AbstractArrow createArrow(Level pLevel, LivingEntity pShooter, ItemStack pAmmo, int pPiercing) {
        AbstractArrow arrow;

        if (pAmmo.getItem() instanceof ArrowItem arrowItem) {
            arrow = arrowItem.createArrow(pLevel, pAmmo, pShooter);
        } else {
            arrow = new Arrow(pLevel, pShooter);
        }

        if (pShooter instanceof Player) {
            arrow.setCritArrow(true);
        }

        arrow.setSoundEvent(SoundEvents.CROSSBOW_HIT);
        arrow.setShotFromCrossbow(true);

        if (pPiercing > 0) {
            arrow.setPierceLevel((byte) pPiercing);
        }

        arrow.setBaseDamage(DTConfigManager.COMMON.scatterCrossbowArrowDamage.get());
        return arrow;
    }

    private static List<ItemStack> getChargedProjectiles(ItemStack pStack) {
        List<ItemStack> projectiles = new ArrayList<>();
        CompoundTag tag = pStack.getTag();

        if (tag != null && tag.contains("ChargedProjectiles", Tag.TAG_LIST)) {
            ListTag listTag = tag.getList("ChargedProjectiles", Tag.TAG_COMPOUND);

            for (int i = 0; i < listTag.size(); i++) {
                projectiles.add(ItemStack.of(listTag.getCompound(i)));
            }
        }

        return projectiles;
    }

    private static void storeChargedProjectiles(ItemStack pStack, List<ItemStack> pProjectiles) {
        ListTag listTag = new ListTag();

        for (ItemStack projectile : pProjectiles) {
            listTag.add(projectile.save(new CompoundTag()));
        }

        pStack.getOrCreateTag().put("ChargedProjectiles", listTag);
        setCharged(pStack, true);
    }

    private static void clearChargedProjectiles(ItemStack pStack) {
        CompoundTag tag = pStack.getTag();

        if (tag != null) {
            tag.remove("ChargedProjectiles");
        }

        setCharged(pStack, false);
    }
}

package com.ratrod.dungeonstakeover.common.item.weapons;

import com.ratrod.dungeonstakeover.config.DTConfigManager;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class ScatterCrossbowItem extends CrossbowItem {

    public ScatterCrossbowItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void releaseUsing(ItemStack pStack, Level pLevel, LivingEntity pEntity, int pTimeLeft) {
        int usedTicks = this.getUseDuration(pStack, pEntity) - pTimeLeft;
        float power = Math.min((float) usedTicks / (float) getChargeDuration(pStack, pEntity), 1.0F);

        if (power < 1.0F || isCharged(pStack)) {
            return;
        }

        int count = pLevel instanceof ServerLevel serverLevel ? EnchantmentHelper.processProjectileCount(serverLevel, pStack, pEntity, 3) : 3;
        List<ItemStack> projectiles = loadProjectiles(pStack, pEntity.getProjectile(pStack), pEntity, count);
        if (projectiles.isEmpty()) {
            return;
        }

        pStack.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.of(projectiles));
        pLevel.playSound(null, pEntity.getX(), pEntity.getY(), pEntity.getZ(), SoundEvents.CROSSBOW_LOADING_END, pEntity.getSoundSource(), 1.0F, 1.0F / (pLevel.getRandom().nextFloat() * 0.5F + 1.0F) + 0.2F);
    }

    private static List<ItemStack> loadProjectiles(ItemStack pWeapon, ItemStack pAmmo, LivingEntity pShooter, int pCount) {
        if (pAmmo.isEmpty()) {
            return List.of();
        }

        ItemStack spare = pAmmo.copy();
        ItemStack first = useAmmo(pWeapon, pAmmo, pShooter, false);
        if (first.isEmpty()) {
            return List.of();
        }

        List<ItemStack> projectiles = new ArrayList<>(pCount);
        projectiles.add(first);

        for (int i = 1; i < pCount; i++) {
            ItemStack extra = useAmmo(pWeapon, spare, pShooter, true);
            if (extra.isEmpty()) {
                break;
            }

            projectiles.add(extra);
        }

        return projectiles;
    }

    @Override
    protected Projectile createProjectile(Level pLevel, LivingEntity pShooter, ItemStack pWeapon, ItemStack pAmmo, boolean pIsCrit) {
        Projectile projectile = super.createProjectile(pLevel, pShooter, pWeapon, pAmmo, pIsCrit);

        if (projectile instanceof AbstractArrow arrow) {
            arrow.setBaseDamage(DTConfigManager.COMMON.scatterCrossbowArrowDamage.get());
        }

        return projectile;
    }

    @Override
    protected void shoot(ServerLevel pLevel, LivingEntity pShooter, InteractionHand pHand, ItemStack pWeapon, List<ItemStack> pProjectiles, float pVelocity, float pInaccuracy, boolean pIsCrit, @Nullable LivingEntity pTarget) {
        float spread = Math.max(10.0F, EnchantmentHelper.processProjectileSpread(pLevel, pWeapon, pShooter, 0.0F));
        float step = pProjectiles.size() == 1 ? 0.0F : 2.0F * spread / (float) (pProjectiles.size() - 1);
        float base = (float) ((pProjectiles.size() - 1) % 2) * step / 2.0F;
        float direction = 1.0F;

        for (int i = 0; i < pProjectiles.size(); i++) {
            ItemStack itemstack = pProjectiles.get(i);
            if (itemstack.isEmpty()) {
                continue;
            }

            float angle = base + direction * (float) ((i + 1) / 2) * step;
            direction = -direction;
            Projectile projectile = this.createProjectile(pLevel, pShooter, pWeapon, itemstack, pIsCrit);

            if (projectile instanceof AbstractArrow arrow && i > 0) {
                arrow.setBaseDamage(arrow.getBaseDamage() * DTConfigManager.COMMON.scatterCrossbowMultiHitDamageMultiplier.get());
            }

            this.shootProjectile(pShooter, projectile, i, pVelocity, pInaccuracy, angle, pTarget);
            pLevel.addFreshEntity(projectile);
            pWeapon.hurtAndBreak(this.getDurabilityUse(itemstack), pShooter, LivingEntity.getSlotForHand(pHand));

            if (pWeapon.isEmpty()) {
                break;
            }
        }
    }
}

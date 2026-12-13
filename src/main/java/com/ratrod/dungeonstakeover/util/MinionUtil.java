package com.ratrod.dungeonstakeover.util;

import com.ratrod.dungeonstakeover.common.entities.DTMinion;
import com.ratrod.dungeonstakeover.common.entities.MinionData;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import org.jetbrains.annotations.Nullable;

public final class MinionUtil {
    private MinionUtil() {
    }

    public static void setMinionOwner(Entity pEntity, @Nullable LivingEntity pOwner) {
        pEntity.getData(DTAttachments.MINION_DATA).setOwnerUUID(pOwner == null ? null : pOwner.getUUID());
    }

    public static @Nullable LivingEntity getMinionOwner(Entity pEntity) {
        if (pEntity instanceof DTMinion minion) {
            LivingEntity minionOwner = minion.getMinionOwner();

            if (minionOwner != null) {
                return minionOwner;
            }
        }

        MinionData data = pEntity.getExistingDataOrNull(DTAttachments.MINION_DATA);

        if (data == null || data.getOwnerUUID() == null) {
            return null;
        }

        if (pEntity.level() instanceof ServerLevel serverLevel) {
            Entity owner = serverLevel.getEntity(data.getOwnerUUID());

            if (owner instanceof LivingEntity livingOwner) {
                return livingOwner;
            }
        }

        return null;
    }

    public static void setSunImmune(Entity pEntity, boolean pSunImmune) {
        pEntity.getData(DTAttachments.MINION_DATA).setSunImmune(pSunImmune);
    }

    public static boolean isSunImmune(Entity pEntity) {
        if (isMinion(pEntity)) {
            return true;
        }

        MinionData data = pEntity.getExistingDataOrNull(DTAttachments.MINION_DATA);

        return data != null && data.isSunImmune();
    }

    public static boolean isMinion(Entity pEntity) {
        if (pEntity instanceof DTMinion minion && minion.getMinionOwner() != null) {
            return true;
        }

        MinionData data = pEntity.getExistingDataOrNull(DTAttachments.MINION_DATA);

        return data != null && data.getOwnerUUID() != null;
    }

    public static boolean areAllied(Entity pEntity, Entity pOther) {
        LivingEntity owner = getMinionOwner(pEntity);
        LivingEntity otherOwner = getMinionOwner(pOther);

        if (owner != null && (owner == pOther || owner == otherOwner)) {
            return true;
        }

        return otherOwner != null && otherOwner == pEntity;
    }

    public static boolean isAllyOf(Entity pEntity, Entity pTarget) {
        if (pEntity == pTarget) {
            return true;
        }

        if (pEntity.isAlliedTo(pTarget) || pTarget.isAlliedTo(pEntity)) {
            return true;
        }

        return pTarget instanceof OwnableEntity ownable && pEntity.getUUID().equals(ownable.getOwnerUUID());
    }
}

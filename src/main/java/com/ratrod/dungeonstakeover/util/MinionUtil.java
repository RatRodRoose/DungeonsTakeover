package com.ratrod.dungeonstakeover.util;

import com.ratrod.dungeonstakeover.common.entities.DTMinion;
import com.ratrod.dungeonstakeover.common.entities.MinionData;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.nikdo53.neobackports.io.attachment.DataAttachmentRegistry;
import org.jetbrains.annotations.Nullable;

public final class MinionUtil {
    private MinionUtil() {
    }

    private static MinionData getOrCreate(Entity pEntity) {
        MinionData data = DataAttachmentRegistry.get(pEntity, DTAttachments.MINION_DATA.value());

        if (data == null) {
            data = new MinionData();
            DataAttachmentRegistry.set(pEntity, DTAttachments.MINION_DATA.value(), data);
        }

        return data;
    }

    public static void setMinionOwner(Entity pEntity, @Nullable LivingEntity pOwner) {
        MinionData data = getOrCreate(pEntity);
        data.setOwnerUUID(pOwner == null ? null : pOwner.getUUID());
        DataAttachmentRegistry.set(pEntity, DTAttachments.MINION_DATA.value(), data);
    }

    public static @Nullable LivingEntity getMinionOwner(Entity pEntity) {
        if (pEntity instanceof DTMinion minion) {
            LivingEntity minionOwner = minion.getMinionOwner();

            if (minionOwner != null) {
                return minionOwner;
            }
        }

        MinionData data = DataAttachmentRegistry.get(pEntity, DTAttachments.MINION_DATA.value());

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
        MinionData data = getOrCreate(pEntity);
        data.setSunImmune(pSunImmune);
        DataAttachmentRegistry.set(pEntity, DTAttachments.MINION_DATA.value(), data);
    }

    public static boolean isSunImmune(Entity pEntity) {
        if (isMinion(pEntity)) {
            return true;
        }

        MinionData data = DataAttachmentRegistry.get(pEntity, DTAttachments.MINION_DATA.value());

        return data != null && data.isSunImmune();
    }

    public static boolean isMinion(Entity pEntity) {
        if (pEntity instanceof DTMinion minion && minion.getMinionOwner() != null) {
            return true;
        }

        MinionData data = DataAttachmentRegistry.get(pEntity, DTAttachments.MINION_DATA.value());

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

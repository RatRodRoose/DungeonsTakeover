package com.ratrod.dungeonstakeover.util;

import com.ratrod.dungeonstakeover.common.player.SoulData;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import com.ratrod.dungeonstakeover.registry.DTAttributes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class SoulUtil {
    private SoulUtil() {
    }

    public static SoulData getSoulData(Player pPlayer) {
        return pPlayer.getData(DTAttachments.SOUL_DATA);
    }

    public static int getSoulGathering(Player pPlayer) {
        return Mth.floor(pPlayer.getAttributeValue(DTAttributes.SOUL_GATHERING));
    }

    public static void addSouls(Player pPlayer, int pAmount) {
        SoulData data = getSoulData(pPlayer);
        data.addSouls(pAmount);
        pPlayer.syncData(DTAttachments.SOUL_DATA);
    }

    public static int getSouls(Player pPlayer) {
        return getSoulData(pPlayer).getSouls();
    }

    public static boolean hasSouls(Player pPlayer, int pAmount) {
        return getSoulData(pPlayer).getSouls() >= pAmount;
    }

    public static boolean spendSouls(Player pPlayer, int pAmount) {
        if (pAmount <= 0) {
            return true;
        }

        SoulData data = getSoulData(pPlayer);

        if (data.getSouls() < pAmount) {
            return false;
        }

        data.addSouls(-pAmount);
        pPlayer.syncData(DTAttachments.SOUL_DATA);
        return true;
    }
}

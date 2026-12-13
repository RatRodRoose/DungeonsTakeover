package com.ratrod.dungeonstakeover.client.misc;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;

import java.util.Map;
import java.util.UUID;

public class ClientBossBarData {
    private static final Map<UUID, DynamicData> BOSS = new Object2ObjectArrayMap<>();

    public static void setBossData(UUID bossBarId, int idx, Map<String, Integer> values) {
        BOSS.put(bossBarId, new DynamicData(idx, values));
    }

    public static int getBossIdx(UUID bossBarId) {
        DynamicData data = BOSS.get(bossBarId);
        return (data != null) ? data.id() : -1;
    }

    public static Map<String, Integer> getValues(UUID bossBarId) {
        DynamicData data = BOSS.get(bossBarId);
        return (data != null) ? data.values() : Map.of();
    }

    public static void removeBossBar(UUID bossBarId) {
        BOSS.remove(bossBarId);
    }

    public record DynamicData(int id, Map<String, Integer> values) {
    }
}

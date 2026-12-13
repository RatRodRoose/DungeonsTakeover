package com.ratrod.dungeonstakeover.network.s2c;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.misc.ClientBossBarData;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public record SyncBossBarDataPacket(UUID bossBarId, int bossIdx, Map<String, Integer> values) implements CustomPacketPayload {
    public static final Type<SyncBossBarDataPacket> TYPE = new Type<>(DungeonsTakeover.prefix("sync_boss_bar_data"), SyncBossBarDataPacket.class);

    public static final StreamCodec<SyncBossBarDataPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.UUID,
            SyncBossBarDataPacket::bossBarId,
            ByteBufCodecs.INT,
            SyncBossBarDataPacket::bossIdx,
            ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.INT, 16),
            SyncBossBarDataPacket::values,
            SyncBossBarDataPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @Override
    public void handle(IPayloadContext context) {
        ClientBossBarData.setBossData(this.bossBarId, this.bossIdx, this.values);
    }
}

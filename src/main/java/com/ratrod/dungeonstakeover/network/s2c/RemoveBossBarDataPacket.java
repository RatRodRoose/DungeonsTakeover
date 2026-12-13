package com.ratrod.dungeonstakeover.network.s2c;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.client.misc.ClientBossBarData;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

import java.util.UUID;

public record RemoveBossBarDataPacket(UUID bossBarId) implements CustomPacketPayload {
    public static final Type<RemoveBossBarDataPacket> TYPE = new Type<>(DungeonsTakeover.prefix("remove_boss_bar_data"), RemoveBossBarDataPacket.class);

    public static final StreamCodec<RemoveBossBarDataPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.UUID,
            RemoveBossBarDataPacket::bossBarId,
            RemoveBossBarDataPacket::new
    );

    @Override
    public Type<RemoveBossBarDataPacket> type() {
        return TYPE;
    }

    @Override
    public void handle(IPayloadContext context) {
        ClientBossBarData.removeBossBar(this.bossBarId);
    }
}

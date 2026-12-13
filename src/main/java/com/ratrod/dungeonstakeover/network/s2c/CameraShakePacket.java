package com.ratrod.dungeonstakeover.network.s2c;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.camera.ScreenShakeHandler;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

public record CameraShakePacket(float intensity, int duration, float frequency) implements CustomPacketPayload {
    public static final Type<CameraShakePacket> TYPE = new Type<>(DungeonsTakeover.prefix("camera_shake"), CameraShakePacket.class);

    public static final StreamCodec<CameraShakePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, CameraShakePacket::intensity,
            ByteBufCodecs.INT, CameraShakePacket::duration,
            ByteBufCodecs.FLOAT, CameraShakePacket::frequency,
            CameraShakePacket::new
    );

    @Override
    public Type<CameraShakePacket> type() {
        return TYPE;
    }

    @Override
    public void handle(IPayloadContext context) {
        ScreenShakeHandler.shakeLocal(this.intensity, this.duration, this.frequency);
    }
}

package com.ratrod.dungeonstakeover.network;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.network.c2s.CastArtifactPacket;
import com.ratrod.dungeonstakeover.network.c2s.SetMobSummonerMobPacket;
import com.ratrod.dungeonstakeover.network.c2s.SetSummonMobPacket;
import com.ratrod.dungeonstakeover.network.s2c.CameraShakePacket;
import com.ratrod.dungeonstakeover.network.s2c.ManageAnimationStatePacket;
import com.ratrod.dungeonstakeover.network.s2c.RemoveBossBarDataPacket;
import com.ratrod.dungeonstakeover.network.s2c.SyncBossBarDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.nikdo53.neobackports.event.RegisterPayloadHandlersEvent;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.PacketDistributorNeo;
import net.nikdo53.neobackports.io.networking.PayloadRegistrar;

public class DTNetwork {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1.0", DungeonsTakeover.MOD_ID);

        registrar.playToServer(CastArtifactPacket.TYPE, CastArtifactPacket.CODEC, handler());
        registrar.playToServer(SetSummonMobPacket.TYPE, SetSummonMobPacket.CODEC, handler());
        registrar.playToServer(SetMobSummonerMobPacket.TYPE, SetMobSummonerMobPacket.CODEC, handler());
        registrar.playToClient(ManageAnimationStatePacket.TYPE, ManageAnimationStatePacket.CODEC, handler());
        registrar.playToClient(SyncBossBarDataPacket.TYPE, SyncBossBarDataPacket.CODEC, handler());
        registrar.playToClient(RemoveBossBarDataPacket.TYPE, RemoveBossBarDataPacket.CODEC, handler());
        registrar.playToClient(CameraShakePacket.TYPE, CameraShakePacket.CODEC, handler());
    }

    private static <T extends CustomPacketPayload> PayloadRegistrar.IPayloadHandler<T> handler() {
        return (payload, context) -> payload.handle(context);
    }

    public static void sendToAll(CustomPacketPayload packet) {
        PacketDistributorNeo.sendToAllPlayers(packet);
    }

    public static void sendToTrackingPlayers(Entity entity, CustomPacketPayload packet) {
        PacketDistributorNeo.sendToPlayersTrackingEntityAndSelf(entity, packet);
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload packet) {
        PacketDistributorNeo.sendToPlayer(player, packet);
    }

    public static void sendToServer(CustomPacketPayload packet) {
        PacketDistributorNeo.sendToServer(packet);
    }
}

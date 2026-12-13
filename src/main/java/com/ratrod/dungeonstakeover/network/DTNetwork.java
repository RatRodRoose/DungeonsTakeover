package com.ratrod.dungeonstakeover.network;

import com.ratrod.dungeonstakeover.network.c2s.CastArtifactPacket;
import com.ratrod.dungeonstakeover.network.c2s.SetMobSummonerMobPacket;
import com.ratrod.dungeonstakeover.network.c2s.SetSummonMobPacket;
import com.ratrod.dungeonstakeover.network.s2c.CameraShakePacket;
import com.ratrod.dungeonstakeover.network.s2c.ManageAnimationStatePacket;
import com.ratrod.dungeonstakeover.network.s2c.RemoveBossBarDataPacket;
import com.ratrod.dungeonstakeover.network.s2c.SyncBossBarDataPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class DTNetwork {
    private static final String PROTOCOL_VERSION = "1.0";

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);

        registrar.playToServer(CastArtifactPacket.TYPE, CastArtifactPacket.CODEC, CastArtifactPacket::handle);
        registrar.playToServer(SetSummonMobPacket.TYPE, SetSummonMobPacket.CODEC, SetSummonMobPacket::handle);
        registrar.playToServer(SetMobSummonerMobPacket.TYPE, SetMobSummonerMobPacket.CODEC, SetMobSummonerMobPacket::handle);
        registrar.playToClient(ManageAnimationStatePacket.TYPE, ManageAnimationStatePacket.CODEC, ManageAnimationStatePacket::handle);
        registrar.playToClient(SyncBossBarDataPacket.TYPE, SyncBossBarDataPacket.CODEC, SyncBossBarDataPacket::handle);
        registrar.playToClient(RemoveBossBarDataPacket.TYPE, RemoveBossBarDataPacket.CODEC, RemoveBossBarDataPacket::handle);
        registrar.playToClient(CameraShakePacket.TYPE, CameraShakePacket.CODEC, CameraShakePacket::handle);
    }

    public static void sendToAll(CustomPacketPayload packet) {
        PacketDistributor.sendToAllPlayers(packet);
    }

    public static void sendToTrackingPlayers(Entity entity, CustomPacketPayload packet) {
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(entity, packet);
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload packet) {
        PacketDistributor.sendToPlayer(player, packet);
    }

    public static void sendToServer(CustomPacketPayload packet) {
        PacketDistributor.sendToServer(packet);
    }
}

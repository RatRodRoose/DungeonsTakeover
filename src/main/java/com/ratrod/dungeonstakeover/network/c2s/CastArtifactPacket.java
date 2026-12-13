package com.ratrod.dungeonstakeover.network.c2s;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.registry.DTAttachments;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record CastArtifactPacket(int slot) implements CustomPacketPayload {
    public static final Type<CastArtifactPacket> TYPE = new Type<>(DungeonsTakeover.prefix("cast_artifact"));

    public static final StreamCodec<FriendlyByteBuf, CastArtifactPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, CastArtifactPacket::slot,
            CastArtifactPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(CastArtifactPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
                return;
            }

            if (packet.slot() < 0 || packet.slot() >= 3) {
                return;
            }

            ItemStack stack = player.getData(DTAttachments.ARTIFACT_DATA).getItem(packet.slot());

            if (stack.getItem() instanceof ArtifactItem artifact && artifact.canActivate(player)) {
                artifact.cast(player.level(), player, stack);
            }
        });
    }
}

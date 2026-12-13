package com.ratrod.dungeonstakeover.network.c2s;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.item.artifacts.ArtifactItem;
import com.ratrod.dungeonstakeover.common.player.ArtifactData;
import com.ratrod.dungeonstakeover.util.ArtifactUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

public record CastArtifactPacket(int slot) implements CustomPacketPayload {
    public static final Type<CastArtifactPacket> TYPE = new Type<>(DungeonsTakeover.prefix("cast_artifact"), CastArtifactPacket.class);

    public static final StreamCodec<CastArtifactPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, CastArtifactPacket::slot,
            CastArtifactPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @Override
    public void handle(IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {
            return;
        }

        if (this.slot < 0 || this.slot >= 3) {
            return;
        }

        ArtifactData data = ArtifactUtil.getArtifactData(player);
        ItemStack stack = data.getItem(this.slot);

        if (stack.getItem() instanceof ArtifactItem artifact && artifact.canActivate(player)) {
            artifact.cast(player.level(), player, stack);
        }
    }
}

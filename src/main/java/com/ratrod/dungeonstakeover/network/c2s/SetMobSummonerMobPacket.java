package com.ratrod.dungeonstakeover.network.c2s;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.entity.MobSummonerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Optional;

public record SetMobSummonerMobPacket(BlockPos pos, String mobId, Optional<CompoundTag> entityNbt) implements CustomPacketPayload {
    public static final Type<SetMobSummonerMobPacket> TYPE = new Type<>(DungeonsTakeover.prefix("set_mob_summoner_mob"));

    public static final StreamCodec<FriendlyByteBuf, SetMobSummonerMobPacket> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, SetMobSummonerMobPacket::pos,
            ByteBufCodecs.STRING_UTF8, SetMobSummonerMobPacket::mobId,
            ByteBufCodecs.OPTIONAL_COMPOUND_TAG, SetMobSummonerMobPacket::entityNbt,
            SetMobSummonerMobPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SetMobSummonerMobPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
                return;
            }

            if (!player.canUseGameMasterBlocks() || !(player.level().getBlockEntity(packet.pos()) instanceof MobSummonerBlockEntity blockEntity)) {
                return;
            }

            EntityType<?> mobType = EntityType.byString(packet.mobId()).orElse(null);

            if (mobType == null || !(mobType.create(player.level()) instanceof Mob)) {
                return;
            }

            blockEntity.setMobId(EntityType.getKey(mobType).toString());
            blockEntity.setEntityNbt(packet.entityNbt().orElse(null));
        });
    }
}
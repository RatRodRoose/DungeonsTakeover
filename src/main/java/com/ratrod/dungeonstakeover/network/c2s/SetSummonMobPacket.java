package com.ratrod.dungeonstakeover.network.c2s;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.entity.BossSummonerBlockEntity;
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

public record SetSummonMobPacket(BlockPos pos, String mobId, boolean archIllager, Optional<CompoundTag> entityNbt) implements CustomPacketPayload {
    public static final Type<SetSummonMobPacket> TYPE = new Type<>(DungeonsTakeover.prefix("set_summon_mob"));

    public static final StreamCodec<FriendlyByteBuf, SetSummonMobPacket> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, SetSummonMobPacket::pos,
            ByteBufCodecs.STRING_UTF8, SetSummonMobPacket::mobId,
            ByteBufCodecs.BOOL, SetSummonMobPacket::archIllager,
            ByteBufCodecs.OPTIONAL_COMPOUND_TAG, SetSummonMobPacket::entityNbt,
            SetSummonMobPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SetSummonMobPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
                return;
            }

            if (!player.canUseGameMasterBlocks() || !(player.level().getBlockEntity(packet.pos()) instanceof BossSummonerBlockEntity blockEntity)) {
                return;
            }

            EntityType<?> mobType = EntityType.byString(packet.mobId()).orElse(null);

            if (mobType == null || !(mobType.create(player.level()) instanceof Mob)) {
                return;
            }

            blockEntity.setMobId(EntityType.getKey(mobType).toString());
            blockEntity.setArchIllager(packet.archIllager());
            blockEntity.setEntityNbt(packet.entityNbt().orElse(null));
        });
    }
}
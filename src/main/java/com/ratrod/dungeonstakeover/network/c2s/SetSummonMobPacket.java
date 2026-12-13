package com.ratrod.dungeonstakeover.network.c2s;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.common.block.entity.BossSummonerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

import java.util.Optional;

public record SetSummonMobPacket(BlockPos pos, String mobId, boolean archIllager, Optional<CompoundTag> entityNbt) implements CustomPacketPayload {
    public static final Type<SetSummonMobPacket> TYPE = new Type<>(DungeonsTakeover.prefix("set_summon_mob"), SetSummonMobPacket.class);

    public static final StreamCodec<SetSummonMobPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.BLOCK_POS, SetSummonMobPacket::pos,
            ByteBufCodecs.STRING_UTF8, SetSummonMobPacket::mobId,
            ByteBufCodecs.BOOL, SetSummonMobPacket::archIllager,
            ByteBufCodecs.optional(ByteBufCodecs.COMPOUND_TAG), SetSummonMobPacket::entityNbt,
            SetSummonMobPacket::new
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

        if (!player.canUseGameMasterBlocks() || !(player.level().getBlockEntity(this.pos) instanceof BossSummonerBlockEntity blockEntity)) {
            return;
        }

        EntityType<?> mobType = EntityType.byString(this.mobId).orElse(null);

        if (mobType == null || !(mobType.create(player.level()) instanceof Mob)) {
            return;
        }

        blockEntity.setMobId(EntityType.getKey(mobType).toString());
        blockEntity.setArchIllager(this.archIllager);
        blockEntity.setEntityNbt(this.entityNbt.orElse(null));
    }
}

package com.ratrod.dungeonstakeover.network.s2c;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationCall;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationManager;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimation;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimationHost;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ManageAnimationStatePacket(int entityId, int animationId, AnimationCall action) implements CustomPacketPayload {
    public static final Type<ManageAnimationStatePacket> TYPE = new Type<>(DungeonsTakeover.prefix("manage_animation_state"));

    public static final StreamCodec<FriendlyByteBuf, ManageAnimationStatePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ManageAnimationStatePacket::entityId,
            ByteBufCodecs.VAR_INT, ManageAnimationStatePacket::animationId,
            AnimationCall.STREAM_CODEC, ManageAnimationStatePacket::action,
            ManageAnimationStatePacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(ManageAnimationStatePacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            Entity entity = context.player().level().getEntity(packet.entityId);
            if (!(entity instanceof ManagedAnimationHost host)) {
                return;
            }

            AnimationManager<?> manager = host.getAnimationManager();
            if (manager == null) {
                return;
            }

            ManagedAnimation animation = manager.getAnimation(packet.animationId);
            if (animation == null) {
                DungeonsTakeover.LOGGER.debug("Animation index {} is missing.", packet.animationId);
                return;
            }

            switch (packet.action) {
                case STOP -> animation.stop();
                case START -> animation.start();
                case FORCE_START -> animation.forceStart();
            }
        });
    }
}

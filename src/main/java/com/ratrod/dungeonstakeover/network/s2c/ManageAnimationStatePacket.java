package com.ratrod.dungeonstakeover.network.s2c;

import com.ratrod.dungeonstakeover.DungeonsTakeover;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationCall;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationManager;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimation;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimationHost;
import net.minecraft.world.entity.Entity;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

public record ManageAnimationStatePacket(int entityId, int animationId, AnimationCall action) implements CustomPacketPayload {
    public static final Type<ManageAnimationStatePacket> TYPE = new Type<>(DungeonsTakeover.prefix("manage_animation_state"), ManageAnimationStatePacket.class);

    public static final StreamCodec<ManageAnimationStatePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ManageAnimationStatePacket::entityId,
            ByteBufCodecs.VAR_INT, ManageAnimationStatePacket::animationId,
            AnimationCall.STREAM_CODEC, ManageAnimationStatePacket::action,
            ManageAnimationStatePacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @Override
    public void handle(IPayloadContext context) {
        Entity entity = context.player().level().getEntity(this.entityId);

        if (!(entity instanceof ManagedAnimationHost host)) {
            return;
        }

        AnimationManager<?> manager = host.getAnimationManager();

        if (manager == null) {
            return;
        }

        ManagedAnimation animation = manager.getAnimation(this.animationId);

        if (animation == null) {
            DungeonsTakeover.LOGGER.debug("Animation index {} is missing.", this.animationId);
            return;
        }

        switch (this.action) {
            case STOP -> animation.stop();
            case START -> animation.start();
            case FORCE_START -> animation.forceStart();
        }
    }
}

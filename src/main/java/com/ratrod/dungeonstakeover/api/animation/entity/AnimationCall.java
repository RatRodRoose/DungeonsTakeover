package com.ratrod.dungeonstakeover.api.animation.entity;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;

import java.util.function.IntFunction;

public enum AnimationCall {
    START,
    FORCE_START,
    STOP;

    private static final IntFunction<AnimationCall> BY_ID = ByIdMap.continuous(AnimationCall::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final StreamCodec<io.netty.buffer.ByteBuf, AnimationCall> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, AnimationCall::ordinal);
}

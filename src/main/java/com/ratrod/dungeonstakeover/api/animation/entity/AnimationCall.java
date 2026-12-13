package com.ratrod.dungeonstakeover.api.animation.entity;

import net.minecraft.util.ByIdMap;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

import java.util.function.IntFunction;

public enum AnimationCall {
    START,
    FORCE_START,
    STOP;

    private static final IntFunction<AnimationCall> BY_ID = ByIdMap.continuous(AnimationCall::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final StreamCodec<AnimationCall> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, AnimationCall::ordinal);
}

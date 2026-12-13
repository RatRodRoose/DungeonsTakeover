package com.ratrod.dungeonstakeover.common.entities;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.util.INBTSerializable;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class MinionData implements INBTSerializable<CompoundTag> {
    public static final Codec<MinionData> CODEC = CompoundTag.CODEC.xmap(
            tag -> {
                MinionData data = new MinionData();
                data.deserializeNBT(tag);
                return data;
            },
            MinionData::serializeNBT
    );

    private @Nullable UUID ownerUUID;
    private boolean sunImmune;

    public @Nullable UUID getOwnerUUID() {
        return this.ownerUUID;
    }

    public void setOwnerUUID(@Nullable UUID pOwnerUUID) {
        this.ownerUUID = pOwnerUUID;
    }

    public boolean isSunImmune() {
        return this.sunImmune;
    }

    public void setSunImmune(boolean pSunImmune) {
        this.sunImmune = pSunImmune;
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();

        if (this.ownerUUID != null) {
            tag.putUUID("Owner", this.ownerUUID);
        }

        if (this.sunImmune) {
            tag.putBoolean("SunImmune", true);
        }

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag pTag) {
        this.ownerUUID = pTag.hasUUID("Owner") ? pTag.getUUID("Owner") : null;
        this.sunImmune = pTag.getBoolean("SunImmune");
    }
}

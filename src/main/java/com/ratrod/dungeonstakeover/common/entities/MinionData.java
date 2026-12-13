package com.ratrod.dungeonstakeover.common.entities;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.common.util.INBTSerializable;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class MinionData implements INBTSerializable<CompoundTag> {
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
    public CompoundTag serializeNBT(HolderLookup.Provider pProvider) {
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
    public void deserializeNBT(HolderLookup.Provider pProvider, CompoundTag pTag) {
        this.ownerUUID = pTag.hasUUID("Owner") ? pTag.getUUID("Owner") : null;
        this.sunImmune = pTag.getBoolean("SunImmune");
    }
}

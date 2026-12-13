package com.ratrod.dungeonstakeover.common.player;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.common.util.INBTSerializable;

public class SoulData implements INBTSerializable<CompoundTag> {
    public static final StreamCodec<RegistryFriendlyByteBuf, SoulData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            SoulData::getSouls,
            SoulData::new
    );

    private int souls;

    public SoulData() {
    }

    public SoulData(int pSouls) {
        this.souls = Mth.clamp(pSouls, 0, 100);
    }

    public int getSouls() {
        return this.souls;
    }

    public void setSouls(int pSouls) {
        this.souls = Mth.clamp(pSouls, 0, 100);
    }

    public void addSouls(int pAmount) {
        this.setSouls(this.souls + pAmount);
    }

    public boolean isFull() {
        return this.souls >= 100;
    }

    public float getProgress() {
        return (float) this.souls / (float) 100;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider pProvider) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Souls", this.souls);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider pProvider, CompoundTag pTag) {
        this.setSouls(pTag.getInt("Souls"));
    }
}

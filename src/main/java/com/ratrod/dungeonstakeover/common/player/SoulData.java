package com.ratrod.dungeonstakeover.common.player;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraftforge.common.util.INBTSerializable;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

public class SoulData implements INBTSerializable<CompoundTag> {
    public static final StreamCodec<SoulData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            SoulData::getSouls,
            SoulData::new
    );

    public static final Codec<SoulData> CODEC = CompoundTag.CODEC.xmap(
            tag -> {
                SoulData data = new SoulData();
                data.deserializeNBT(tag);
                return data;
            },
            SoulData::serializeNBT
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
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Souls", this.souls);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag pTag) {
        this.setSouls(pTag.getInt("Souls"));
    }
}

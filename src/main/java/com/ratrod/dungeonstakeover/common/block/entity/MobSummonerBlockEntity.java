package com.ratrod.dungeonstakeover.common.block.entity;

import com.ratrod.dungeonstakeover.common.block.MobSummonerBlock;
import com.ratrod.dungeonstakeover.common.entities.misc.MobOrbSummon;
import com.ratrod.dungeonstakeover.registry.DTBlockEntities;
import com.ratrod.dungeonstakeover.registry.DTEffeks;
import com.ratrod.dungeonstakeover.registry.DTEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;

public class MobSummonerBlockEntity extends BlockEntity {
    public static final BlockEntityTicker<MobSummonerBlockEntity> TICKER = MobSummonerBlockEntity::tick;

    private String mobId = "";
    private CompoundTag entityNbt = new CompoundTag();
    private boolean summoning;
    private int checkTimer;

    public MobSummonerBlockEntity(BlockPos pos, BlockState state) {
        super(DTBlockEntities.MOB_SUMMONER.get(), pos, state);
    }

    public String getMobId() {
        return this.mobId;
    }

    public void setMobId(String mobId) {
        this.mobId = mobId;
        this.markUpdated();
    }

    public CompoundTag getEntityNbt() {
        return this.entityNbt;
    }

    public void setEntityNbt(@Nullable CompoundTag pEntityNbt) {
        this.entityNbt = pEntityNbt == null ? new CompoundTag() : pEntityNbt.copy();
        this.markUpdated();
    }

    private void markUpdated() {
        this.setChanged();

        if (this.level != null) {
            this.level.sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), Block.UPDATE_ALL);
        }
    }

    private static void tick(Level level, BlockPos pos, BlockState state, MobSummonerBlockEntity blockEntity) {
        if (level.isClientSide() || blockEntity.summoning || blockEntity.mobId.isEmpty()) {
            return;
        }

        if (++blockEntity.checkTimer < 10) {
            return;
        }

        blockEntity.checkTimer = 0;

        if (blockEntity.findTargetPlayer() != null) {
            blockEntity.startSummon();
        }
    }

    private @Nullable ServerPlayer findTargetPlayer() {
        if (!(this.level instanceof ServerLevel serverLevel)) {
            return null;
        }

        double x = this.getBlockPos().getX() + 0.5D;
        double y = this.getBlockPos().getY() + 0.5D;
        double z = this.getBlockPos().getZ() + 0.5D;

        return serverLevel.getPlayers(player -> player.isAlive() && !player.isCreative() && !player.isSpectator() && player.distanceToSqr(x, y, z) <= 10.0D * 10.0D)
                .stream()
                .min(Comparator.comparingDouble(player -> player.distanceToSqr(x, y, z)))
                .orElse(null);
    }

    private void startSummon() {
        if (this.level == null) {
            return;
        }

        if (!this.summonOrb()) {
            return;
        }

        this.summoning = true;
        this.setChanged();
    }

    private boolean summonOrb() {
        EntityType<?> mobType = EntityType.byString(this.mobId).orElse(null);

        if (mobType == null) {
            return false;
        }

        MobOrbSummon orb = DTEntityTypes.MOB_SUMMON_ORB.get().create(this.level);

        if (orb == null) {
            return false;
        }

        BlockPos pos = this.getBlockPos();

        orb.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, this.getSummonYRot(), 0.0F);
        orb.setMobType(mobType)
                .setEffeks(DTEffeks.ORB_SUMMON_CIRCLE, DTEffeks.ORB_SUMMON)
                .setRemoveBlock(pos)
                .setEntityNbt(this.entityNbt);

        this.level.addFreshEntity(orb);

        return true;
    }

    private float getSummonYRot() {
        return this.getBlockState().getValue(MobSummonerBlock.FACING).toYRot();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        tag.putString("MobId", this.mobId);
        tag.putBoolean("Summoning", this.summoning);

        if (!this.entityNbt.isEmpty()) {
            tag.put("EntityNbt", this.entityNbt.copy());
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        this.mobId = tag.getString("MobId");
        this.entityNbt = tag.getCompound("EntityNbt");
        this.summoning = tag.getBoolean("Summoning");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveCustomOnly(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}

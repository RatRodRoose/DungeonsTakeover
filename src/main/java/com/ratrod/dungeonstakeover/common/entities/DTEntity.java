package com.ratrod.dungeonstakeover.common.entities;

import com.ratrod.dungeonstakeover.api.action.ActionManager;
import com.ratrod.dungeonstakeover.api.action.ManagedActionHost;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationCall;
import com.ratrod.dungeonstakeover.api.animation.entity.AnimationManager;
import com.ratrod.dungeonstakeover.api.animation.entity.ManagedAnimationHost;
import com.ratrod.dungeonstakeover.network.BossBarDataOutput;
import com.ratrod.dungeonstakeover.network.DTNetwork;
import com.ratrod.dungeonstakeover.network.s2c.ManageAnimationStatePacket;
import com.ratrod.dungeonstakeover.network.s2c.RemoveBossBarDataPacket;
import com.ratrod.dungeonstakeover.network.s2c.SyncBossBarDataPacket;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface DTEntity<L extends LivingEntity & ManagedActionHost> extends ManagedAnimationHost, ManagedActionHost {

    default @Nullable AnimationManager<?> getAnimationManager() {
        return null;
    }

    default List<ActionManager<L>> getActionManagers() {
        return List.of();
    }

    default float maceDamageCap() {
        return 40.0F;
    }

    @Override
    default Level getLevel() {
        return ((Entity) this).level();
    }

    @Override
    default int tickCount() {
        return ((Entity) this).tickCount;
    }

    @Override
    default boolean isActive() {
        return ((Entity) this).isAlive();
    }

    @Override
    default RandomSource random() {
        return ((Entity) this).level().getRandom();
    }

    @Override
    default void broadcastAnimationState(int animationId, AnimationCall action) {
        DTNetwork.sendToAll(new ManageAnimationStatePacket(((Entity) this).getId(), animationId, action));
    }

    default void addBossBarPlayer(ServerBossEvent bossEvent, ServerPlayer player, int bossIdx) {
        this.addBossBarPlayer(bossEvent, player, bossIdx, this.bossBarValues());
    }

    default void addBossBarPlayer(ServerBossEvent bossEvent, ServerPlayer player, int bossIdx, Map<String, Integer> values) {
        bossEvent.addPlayer(player);
        DTNetwork.sendToPlayer(player, new SyncBossBarDataPacket(bossEvent.getId(), bossIdx, values));
    }

    default Map<String, Integer> bossBarValues() {
        BossBarDataOutput output = new BossBarDataOutput();
        this.writeBossBarData(output);
        return output.build();
    }

    default void writeBossBarData(BossBarDataOutput output) {
    }

    default void syncBossBarData(ServerBossEvent bossEvent, int bossIdx) {
        this.syncBossBarData(bossEvent, bossIdx, this.bossBarValues());
    }

    default void syncBossBarData(ServerBossEvent bossEvent, int bossIdx, Map<String, Integer> values) {
        SyncBossBarDataPacket packet = new SyncBossBarDataPacket(bossEvent.getId(), bossIdx, values);
        for (ServerPlayer player : bossEvent.getPlayers()) {
            DTNetwork.sendToPlayer(player, packet);
        }
    }

    default void removeBossBarPlayer(ServerBossEvent bossEvent, ServerPlayer player) {
        bossEvent.removePlayer(player);
        DTNetwork.sendToPlayer(player, new RemoveBossBarDataPacket(bossEvent.getId()));
    }
}

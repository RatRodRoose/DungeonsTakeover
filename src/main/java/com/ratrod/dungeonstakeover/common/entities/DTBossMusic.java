package com.ratrod.dungeonstakeover.common.entities;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;

public interface DTBossMusic {

    BossMusicTheme musicTheme();

    boolean isAggroed();

    default void syncAggroed(EntityDataAccessor<Boolean> pAccessor) {
        Entity entity = (Entity) this;
        entity.getEntityData().set(pAccessor, entity instanceof Mob mob && mob.getTarget() != null);
    }
}

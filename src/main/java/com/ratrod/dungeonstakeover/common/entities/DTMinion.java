package com.ratrod.dungeonstakeover.common.entities;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

public interface DTMinion {

    @Nullable
    LivingEntity getMinionOwner();
}

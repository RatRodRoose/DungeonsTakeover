package com.ratrod.dungeonstakeover.api.action;

import net.minecraft.util.RandomSource;

public interface ManagedActionHost {

    boolean isActive();

    RandomSource random();
}
package com.ratrod.dungeonstakeover.common.entities.ai.controls.pathnav;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class StaticPathNavigation extends GroundPathNavigation {

    public StaticPathNavigation(Mob pMob, Level pLevel) {
        super(pMob, pLevel);
    }

    @Override
    public boolean moveTo(double pX, double pY, double pZ, double pSpeed) {
        return false;
    }

    @Override
    public boolean moveTo(double pX, double pY, double pZ, int pAccuracy, double pSpeed) {
        return false;
    }

    @Override
    public boolean moveTo(Entity pEntity, double pSpeed) {
        return false;
    }

    @Override
    public boolean moveTo(Path pPath, double pSpeed) {
        return false;
    }

    @Override
    protected @Nullable Path createPath(Set<BlockPos> pTargets, int pAccuracy, boolean pCanReach, int pMaxPathLength, float pMaxVisitedNodesMultiplier) {
        return null;
    }

    @Override
    public boolean canUpdatePath() {
        return false;
    }

    @Override
    public void tick() {
    }
}

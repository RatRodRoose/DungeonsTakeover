package com.ratrod.dungeonstakeover.common.entities.ai.controls.move;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;

public class StaticMoveControl extends MoveControl {

    public StaticMoveControl(Mob pMob) {
        super(pMob);
    }

    @Override
    public void tick() {
        this.operation = Operation.WAIT;
        this.mob.setSpeed(0.0F);
        this.mob.setZza(0.0F);
        this.mob.setXxa(0.0F);
    }
}

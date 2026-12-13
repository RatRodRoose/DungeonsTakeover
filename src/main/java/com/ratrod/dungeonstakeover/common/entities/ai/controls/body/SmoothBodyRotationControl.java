package com.ratrod.dungeonstakeover.common.entities.ai.controls.body;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;

public class SmoothBodyRotationControl extends BodyRotationControl {
    protected final Mob owner;
    protected int curRotTime;
    protected float targetHeadRot;
    protected double[] xRotHist = new double[7];
    protected double[] zRotHist = new double[7];

    public SmoothBodyRotationControl(Mob owner) {
        super(owner);
        this.owner = owner;
    }

    @Override
    public void clientTick() {
        for (int i = 6; i > 0; i--) {
            this.xRotHist[i] = xRotHist[i - 1];
            this.zRotHist[i] = zRotHist[i - 1];
        }

        this.xRotHist[0] = owner.getX();
        this.zRotHist[0] = owner.getZ();

        if (isOwnerMoving()) {
            owner.yBodyRot = owner.getYRot();

            rotateHeadIfNecessary();

            this.targetHeadRot = owner.yHeadRot;
            this.curRotTime = 0;
        } else if (owner.getPassengers().isEmpty() || !(owner.getPassengers().get(0) instanceof Mob)) {
            float rotLimit = 75;

            if (Math.abs(owner.yHeadRot - targetHeadRot) > 15) {
                this.curRotTime = 0;
                this.targetHeadRot = owner.yHeadRot;
                rotateBodyIfNecessary();
            } else {
                final int rotSpeed = 10;

                this.curRotTime++;

                if (curRotTime > rotSpeed) rotLimit = Math.max(1 - (curRotTime - rotSpeed) / rotSpeed, 0) * 75;

                owner.yBodyRot = approachRot(owner.yHeadRot, owner.yBodyRot, rotLimit);
            }
        }
    }

    protected boolean isOwnerMoving() {
        double dx = owner.getX() - owner.xo;
        double dz = owner.getZ() - owner.zo;
        double dxSqr = dx * dx;
        double dzSqr = dz * dz;

        return dxSqr + dzSqr > 2.500000277905201E-7;
    }

    private double meanDelta(double[] rotHist) {
        return mean(rotHist, 0) - mean(rotHist, 3);
    }

    private double mean(double[] rotHist, int startingIndex) {
        double curMean = 0;

        for (int i = 0; i < 3; i++) curMean += rotHist[i + startingIndex];

        return curMean / rotHist.length;
    }

    private static float approachRot(float curRot, float targetRot, float rotThreshold) {
        float rotDelta = Mth.degreesDifference(targetRot, curRot);

        if (rotDelta < -rotThreshold) rotDelta = -rotThreshold;
        else if (rotDelta >= rotThreshold) rotDelta = rotThreshold;

        return targetRot + rotDelta * 0.55F;
    }

    public int getRotationTickThreshold() {
        return 7;
    }

    private void rotateBodyIfNecessary() {
        this.owner.yBodyRot = Mth.rotateIfNecessary(this.owner.yBodyRot, this.owner.yHeadRot, (float) this.owner.getMaxHeadYRot());
    }

    private void rotateHeadIfNecessary() {
        this.owner.yHeadRot = Mth.rotateIfNecessary(this.owner.yHeadRot, this.owner.yBodyRot, (float) this.owner.getMaxHeadYRot());
    }
}
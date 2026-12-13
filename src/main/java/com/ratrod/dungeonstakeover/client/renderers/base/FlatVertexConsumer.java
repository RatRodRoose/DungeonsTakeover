package com.ratrod.dungeonstakeover.client.renderers.base;

import com.mojang.blaze3d.vertex.VertexConsumer;

public class FlatVertexConsumer implements VertexConsumer {
    private final VertexConsumer delegate;

    public FlatVertexConsumer(VertexConsumer pDelegate) {
        this.delegate = pDelegate;
    }

    @Override
    public VertexConsumer vertex(double pX, double pY, double pZ) {
        this.delegate.vertex(pX, pY, pZ);

        return this;
    }

    @Override
    public VertexConsumer color(int pRed, int pGreen, int pBlue, int pAlpha) {
        this.delegate.color(pRed, pGreen, pBlue, pAlpha);

        return this;
    }

    @Override
    public VertexConsumer uv(float pU, float pV) {
        this.delegate.uv(pU, pV);

        return this;
    }

    @Override
    public VertexConsumer overlayCoords(int pU, int pV) {
        this.delegate.overlayCoords(pU, pV);

        return this;
    }

    @Override
    public VertexConsumer uv2(int pU, int pV) {
        this.delegate.uv2(pU, pV);

        return this;
    }

    @Override
    public VertexConsumer normal(float pNormalX, float pNormalY, float pNormalZ) {
        this.delegate.normal(0.0F, 1.0F, 0.0F);

        return this;
    }

    @Override
    public void endVertex() {
        this.delegate.endVertex();
    }

    @Override
    public void defaultColor(int pDefaultR, int pDefaultG, int pDefaultB, int pDefaultA) {
        this.delegate.defaultColor(pDefaultR, pDefaultG, pDefaultB, pDefaultA);
    }

    @Override
    public void unsetDefaultColor() {
        this.delegate.unsetDefaultColor();
    }
}

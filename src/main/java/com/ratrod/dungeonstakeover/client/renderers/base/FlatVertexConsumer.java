package com.ratrod.dungeonstakeover.client.renderers.base;

import com.mojang.blaze3d.vertex.VertexConsumer;

public class FlatVertexConsumer implements VertexConsumer {
    private final VertexConsumer delegate;

    public FlatVertexConsumer(VertexConsumer pDelegate) {
        this.delegate = pDelegate;
    }

    @Override
    public VertexConsumer addVertex(float pX, float pY, float pZ) {
        this.delegate.addVertex(pX, pY, pZ);

        return this;
    }

    @Override
    public VertexConsumer setColor(int pRed, int pGreen, int pBlue, int pAlpha) {
        this.delegate.setColor(pRed, pGreen, pBlue, pAlpha);

        return this;
    }

    @Override
    public VertexConsumer setUv(float pU, float pV) {
        this.delegate.setUv(pU, pV);

        return this;
    }

    @Override
    public VertexConsumer setUv1(int pU, int pV) {
        this.delegate.setUv1(pU, pV);

        return this;
    }

    @Override
    public VertexConsumer setUv2(int pU, int pV) {
        this.delegate.setUv2(pU, pV);

        return this;
    }

    @Override
    public VertexConsumer setNormal(float pNormalX, float pNormalY, float pNormalZ) {
        this.delegate.setNormal(0.0F, 1.0F, 0.0F);

        return this;
    }
}

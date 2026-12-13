package com.ratrod.dungeonstakeover.api.action;

public abstract class ManagedAction<T extends ManagedActionHost> {

    public final T host;
    public int timer;

    public ManagedAction(T host) {
        this.host = host;
    }

    public abstract boolean canStart();

    public abstract boolean onTick();

    public void onStart() {
    }

    public void onStop() {
    }

    public int getTimer() {
        return timer;
    }
}
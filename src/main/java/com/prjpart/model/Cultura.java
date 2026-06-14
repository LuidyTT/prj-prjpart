package com.prjpart.model;

public abstract class Cultura {

    public final void produzir() {
        prepararSolo();
        plantar();
        crescer();
        colher();
    }

    protected void prepararSolo() {
        System.out.println("[" + getNome() + "] Preparando solo...");
    }

    protected void crescer() {
        System.out.println("[" + getNome() + "] Aguardando crescimento...");
    }

    protected abstract String getNome();
    protected abstract void plantar();
    protected abstract void colher();
}

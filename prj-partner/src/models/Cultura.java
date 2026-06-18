/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author luidy
 */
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

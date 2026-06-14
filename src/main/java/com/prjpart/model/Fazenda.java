package com.prjpart.model;

import java.util.ArrayList;
import java.util.List;

public class Fazenda {

    private static Fazenda instancia;
    private List<Trator> tratores;

    private Fazenda() {
        this.tratores = new ArrayList<>();
        System.out.println("Fazenda criada (Singleton)");
    }

    public static Fazenda getInstancia() {
        if (instancia == null) {
            instancia = new Fazenda();
        }
        return instancia;
    }

    public void adicionarTrator(Trator trator) {
        tratores.add(trator);
    }

    public List<Trator> getTratores() {
        return tratores;
    }
}

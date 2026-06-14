package com.prjpart.template;

import com.prjpart.model.Cultura;

public class Soja extends Cultura {

    @Override
    protected String getNome() {
        return "Soja";
    }

    @Override
    protected void plantar() {
        System.out.println("[Soja] Plantando soja...");
    }

    @Override
    protected void colher() {
        System.out.println("[Soja] Colhendo soja!");
    }
}

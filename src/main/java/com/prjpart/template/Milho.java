package com.prjpart.template;

import com.prjpart.model.Cultura;

public class Milho extends Cultura {

    @Override
    protected String getNome() {
        return "Milho";
    }

    @Override
    protected void plantar() {
        System.out.println("[Milho] Plantando milho...");
    }

    @Override
    protected void colher() {
        System.out.println("[Milho] Colhendo milho!");
    }
}

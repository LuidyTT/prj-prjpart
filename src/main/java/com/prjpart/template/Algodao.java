package com.prjpart.template;

import com.prjpart.model.Cultura;

public class Algodao extends Cultura {

    @Override
    protected String getNome() {
        return "Algodao";
    }

    @Override
    protected void plantar() {
        System.out.println("[Algodao] Plantando algodao...");
    }

    @Override
    protected void colher() {
        System.out.println("[Algodao] Colhendo algodao!");
    }
}

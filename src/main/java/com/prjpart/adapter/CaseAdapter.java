package com.prjpart.adapter;

import com.prjpart.factory.Maquina;

public class CaseAdapter implements Maquina {

    private CaseAPI api;

    public CaseAdapter() {
        this.api = new CaseAPI();
    }

    @Override
    public void ligar() {
        api.powerOn();
    }

    @Override
    public String getNome() {
        return "Case";
    }
}

package com.prjpart.adapter;

import com.prjpart.factory.Maquina;

public class NewHollandAdapter implements Maquina {

    private NewHollandAPI api;

    public NewHollandAdapter() {
        this.api = new NewHollandAPI();
    }

    @Override
    public void ligar() {
        api.turnOn();
    }

    @Override
    public String getNome() {
        return "New Holland";
    }
}

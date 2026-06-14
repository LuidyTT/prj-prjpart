package com.prjpart.adapter;

import com.prjpart.factory.Maquina;

public class JohnDeereAdapter implements Maquina {

    private JohnDeereAPI api;

    public JohnDeereAdapter() {
        this.api = new JohnDeereAPI();
    }

    @Override
    public void ligar() {
        api.startEngine();
    }

    @Override
    public String getNome() {
        return "John Deere";
    }
}

package com.prjpart.factory;

import com.prjpart.adapter.CaseAdapter;
import com.prjpart.adapter.JohnDeereAdapter;
import com.prjpart.adapter.NewHollandAdapter;
import com.prjpart.model.Trator;

public class MaquinaFactory {

    public static Trator criar(String marca) {
        System.out.println("[Factory] Criando trator " + marca + "...");
        switch (marca.toUpperCase()) {
            case "JOHN_DEERE":
                return new Trator(new JohnDeereAdapter());
            case "NEW_HOLLAND":
                return new Trator(new NewHollandAdapter());
            case "CASE":
                return new Trator(new CaseAdapter());
            default:
                throw new IllegalArgumentException("Marca desconhecida: " + marca);
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import adapter.CaseAdapter;
import adapter.JohnDeereAdapter;
import adapter.NewHollandAdapter;
import models.Trator;

/**
 *
 * @author luidy
 */
public class Maquina {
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

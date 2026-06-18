/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

import models.IMaquina;

/**
 *
 * @author luidy
 */
public class NewHollandAdapter implements IMaquina {
    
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

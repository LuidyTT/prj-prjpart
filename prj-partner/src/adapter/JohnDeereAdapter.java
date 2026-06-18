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
public class JohnDeereAdapter implements IMaquina {
    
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

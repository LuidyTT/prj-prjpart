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
public class CaseAdapter implements IMaquina {
    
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

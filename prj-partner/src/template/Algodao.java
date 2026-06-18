/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package template;

import models.Cultura;

/**
 *
 * @author luidy
 */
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

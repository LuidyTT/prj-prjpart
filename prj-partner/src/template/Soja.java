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
public class Soja extends Cultura {
    
    @Override
    protected String getNome() {
        return "Soja";
    }

    @Override
    protected void plantar() {
        System.out.println("[Soja] Plantando soja...");
    }

    @Override
    protected void colher() {
        System.out.println("[Soja] Colhendo soja!");
    }
    
}

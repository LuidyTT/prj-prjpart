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
public class Milho extends Cultura{
    
    @Override
    protected String getNome() {
        return "Milho";
    }

    @Override
    protected void plantar() {
        System.out.println("[Milho] Plantando milho...");
    }

    @Override
    protected void colher() {
        System.out.println("[Milho] Colhendo milho!");
    }
    
}

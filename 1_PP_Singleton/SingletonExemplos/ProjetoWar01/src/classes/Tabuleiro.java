/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

/**
 *
 * @author eugeniojulio
 */
public class Tabuleiro {
    private String identificador = null;
    private int quantidadeDeJogadores = 0;
    
    public  Tabuleiro(String identificador){
      this.identificador = identificador;
    }
    public String getIdentificador(){return identificador;}

    public int getQuantidadeDeJogadores() {
        return quantidadeDeJogadores;
    }

    public void setQuantidadeDeJogadores() {
        this.quantidadeDeJogadores++;
    }
    
}

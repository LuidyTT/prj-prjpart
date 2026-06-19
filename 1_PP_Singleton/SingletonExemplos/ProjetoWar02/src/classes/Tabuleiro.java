/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

public class Tabuleiro {
    private String identificador = null;
    private int quantidadeDeJogadores = 0;
    
    //Atributo Estatico de controle de instancia
    private static Tabuleiro tabulerioUnico = null;
    
    //Construtor Private
    private  Tabuleiro(String identificador){
      this.identificador = identificador;
    }
    
    //Metodo estatico para obter a instancia unica da classe
    public static Tabuleiro getInstanciaDoTabuleiro(String identificador){
        if(tabulerioUnico == null) 
          tabulerioUnico = new Tabuleiro(identificador);
        return tabulerioUnico;
    }
    
    public String getIdentificador(){return identificador;}

    public int getQuantidadeDeJogadores() {
        return quantidadeDeJogadores;
    }

    public void setQuantidadeDeJogadores() {
        this.quantidadeDeJogadores++;
    }
    
}

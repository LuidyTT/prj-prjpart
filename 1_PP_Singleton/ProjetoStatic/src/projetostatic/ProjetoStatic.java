/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projetostatic;
import matematica.*;
/**
 *
 * @author ejmcc
 */
public class ProjetoStatic {

  /**
   * @param args the command line arguments
   */
  public static void main(String[] args) {
    // TODO code application logic here
    Operadores calculo = new Operadores(10, 4);
    System.out.println("Classe Operadores");
    System.out.println("Adicinar: " + calculo.adicionar());
    System.out.println("Multiplicar: " + calculo.multiplicar());
    
    System.out.println("++++++++++++++++++++++++");
    OperadoresS.numero1 = 20;
    OperadoresS.numero2 = 30;
    System.out.println("Classe OperadoresS");
    System.out.println("Adicinar: " + OperadoresS.adicionar());
    System.out.println("Multiplicar: " + OperadoresS.multiplicar());
    System.out.println("Subtrair: " + OperadoresS.subtrair(10, 5));
  }
  
}

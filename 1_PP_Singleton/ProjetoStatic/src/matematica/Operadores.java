/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matematica;

public class Operadores {
  //Atributos
    private int numero1 = 0;
    private int numero2 = 0;
  //Metodos
    public Operadores(int numero1, int numero2){
      this.numero1 = numero1;
      this.numero2 = numero2;
    }
    public int adicionar(){
      return (numero1 + numero2);
    }
    public int multiplicar(){
      return (numero1 * numero2);
    }
}

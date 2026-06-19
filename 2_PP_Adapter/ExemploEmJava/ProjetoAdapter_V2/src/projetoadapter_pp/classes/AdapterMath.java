/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoadapter_pp.classes;
import projetoadapter_pp.interfaces.IMatematicaInt;
/**
 *
 * @author ejmcc
 */
public class AdapterMath implements IMatematicaInt{
  
  @Override
  public int potenciaInt(int base, int expoente) {
      int valor = (int)(Math.pow(base, expoente));
      return valor;  
  }

  @Override
  public int raizQuadradaInt(int valor) {
      return (int)(Math.sqrt(valor));
  }
  
}

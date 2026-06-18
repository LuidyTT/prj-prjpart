/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import factory.Maquina;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author luidy
 */
public class Trator {
    
    private IMaquina maquina;
    private List<ISensor> sensores;

    public Trator(IMaquina maquina) {
        this.maquina = maquina;
        this.sensores = new ArrayList<>();
    }

    public void ligar() {
        maquina.ligar();
    }

    public String getNome() {
        return maquina.getNome();
    }

    public void adicionarSensor(ISensor sensor) {
        sensores.add(sensor);
        System.out.println("Trator " + getNome() + " recebeu sensor: " + sensor.getDescricao());
    }

    public void colher(Cultura cultura) {
        System.out.println("Trator " + getNome() + " iniciando colheita...");
        cultura.produzir();
    }

    public Sensor getSensorIterator() {
        ISensor[] array = sensores.toArray(new ISensor[0]);
        return new Sensor(array, array.length);
    }

}
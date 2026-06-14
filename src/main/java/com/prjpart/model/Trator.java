package com.prjpart.model;

import com.prjpart.decorator.Sensor;
import com.prjpart.factory.Maquina;
import com.prjpart.iterator.SensorIterator;

import java.util.ArrayList;
import java.util.List;

public class Trator {

    private Maquina maquina;
    private List<Sensor> sensores;

    public Trator(Maquina maquina) {
        this.maquina = maquina;
        this.sensores = new ArrayList<>();
    }

    public void ligar() {
        maquina.ligar();
    }

    public String getNome() {
        return maquina.getNome();
    }

    public void adicionarSensor(Sensor sensor) {
        sensores.add(sensor);
        System.out.println("Trator " + getNome() + " recebeu sensor: " + sensor.getDescricao());
    }

    public void colher(Cultura cultura) {
        System.out.println("Trator " + getNome() + " iniciando colheita...");
        cultura.produzir();
    }

    public SensorIterator getSensorIterator() {
        Sensor[] array = sensores.toArray(new Sensor[0]);
        return new SensorIterator(array, array.length);
    }
}

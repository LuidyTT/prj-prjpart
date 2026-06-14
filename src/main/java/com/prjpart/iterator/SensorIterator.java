package com.prjpart.iterator;

import com.prjpart.decorator.Sensor;

public class SensorIterator {

    private Sensor[] sensores;
    private int posicao;
    private int total;

    public SensorIterator(Sensor[] sensores, int total) {
        this.sensores = sensores;
        this.posicao = 0;
        this.total = total;
    }

    public boolean hasNext() {
        return posicao < total;
    }

    public Sensor next() {
        return sensores[posicao++];
    }
}

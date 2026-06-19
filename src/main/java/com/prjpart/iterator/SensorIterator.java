package com.prjpart.iterator;

import com.prjpart.decorator.Sensor;
import java.util.Iterator;

public class SensorIterator implements Iterator<Sensor> {

    private Sensor[] sensores;
    private int posicao;
    private int total;

    public SensorIterator(Sensor[] sensores, int total) {
        this.sensores = sensores;
        this.posicao = 0;
        this.total = total;
    }

    @Override
    public boolean hasNext() {
        return posicao < total;
    }

    @Override
    public Sensor next() {
        return sensores[posicao++];
    }
}

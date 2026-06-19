package models;

import java.util.Iterator;

public class Sensor implements Iterator<ISensor> {

    private ISensor[] sensores;
    private int posicao;
    private int total;

    public Sensor(ISensor[] sensores, int total) {
        this.sensores = sensores;
        this.posicao = 0;
        this.total = total;
    }

    @Override
    public boolean hasNext() {
        return posicao < total;
    }

    @Override
    public ISensor next() {
        return sensores[posicao++];
    }
}
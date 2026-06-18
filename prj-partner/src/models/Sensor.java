package models;

public class Sensor {
    
   private ISensor[] sensores;
    private int posicao;
    private int total;

    public Sensor(ISensor[] sensores, int total) {
        this.sensores = sensores;
        this.posicao = 0;
        this.total = total;
    }

    public boolean hasNext() {
        return posicao < total;
    }

    public ISensor next() {
        return sensores[posicao++];
    }

}
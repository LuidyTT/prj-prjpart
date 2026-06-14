package com.prjpart.decorator;

public class IADecorator extends SensorDecorator {

    public IADecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "IA + " + sensor.getDescricao();
    }
}

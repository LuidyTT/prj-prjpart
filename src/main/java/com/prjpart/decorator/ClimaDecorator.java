package com.prjpart.decorator;

public class ClimaDecorator extends SensorDecorator {

    public ClimaDecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "Clima + " + sensor.getDescricao();
    }
}

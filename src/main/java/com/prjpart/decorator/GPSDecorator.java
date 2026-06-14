package com.prjpart.decorator;

public class GPSDecorator extends SensorDecorator {

    public GPSDecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "GPS + " + sensor.getDescricao();
    }
}

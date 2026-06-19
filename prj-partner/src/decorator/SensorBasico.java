package decorator;

import models.ISensor;

public class SensorBasico implements ISensor {

    @Override
    public String getDescricao() {
        return "Sensor";
    }
}

package decorator;

public class GPSDecorator extends SensorDecorator {

    public GPSDecorator(models.ISensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "GPS + " + sensor.getDescricao();
    }
}

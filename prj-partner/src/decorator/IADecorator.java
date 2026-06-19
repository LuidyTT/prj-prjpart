package decorator;

public class IADecorator extends SensorDecorator {

    public IADecorator(models.ISensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "IA + " + sensor.getDescricao();
    }
}

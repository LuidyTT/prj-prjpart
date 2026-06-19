/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorator;

public class ClimaDecorator extends SensorDecorator {

    public ClimaDecorator(models.ISensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "Clima + " + sensor.getDescricao();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorator;

import models.ISensor;

/**
 *
 * @author luidy
 */
public abstract class SensorDecorator implements ISensor{
    
        protected ISensor sensor;

    public SensorDecorator(ISensor sensor) {
        this.sensor = sensor;
    }
    
}

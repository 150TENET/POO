package core;

import devices.Sensors.TemperatureSensor;

public class LowTemperatureCondition implements Condition {

    private TemperatureSensor sensor;
    private double threshold;

    public LowTemperatureCondition(TemperatureSensor sensor, double threshold) {
        this.sensor = sensor;
        this.threshold = threshold;
    }

    @Override
    public boolean evaluate() {
        return sensor.getTemperature() < threshold;
    }
}
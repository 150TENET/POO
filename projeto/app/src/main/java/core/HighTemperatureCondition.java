package core;

import devices.Sensors.TemperatureSensor;

/**
 * Condition: Temperature above threshold
 */
public class HighTemperatureCondition implements Condition {
    private final TemperatureSensor sensor;
    private final double threshold;

    public HighTemperatureCondition(TemperatureSensor sensor, double threshold) {
        this.sensor = sensor;
        this.threshold = threshold;
    }

    @Override
    public boolean evaluate() {
        return sensor != null && sensor.getTemperature() > threshold;
    }
}

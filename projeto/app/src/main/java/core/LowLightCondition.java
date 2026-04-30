package core;

import devices.Sensors.LightSensor;

public class LowLightCondition implements Condition {

    private LightSensor sensor;
    private double threshold;

    public LowLightCondition(LightSensor sensor, double threshold) {
        this.sensor = sensor;
        this.threshold = threshold;
    }

    @Override
    public boolean evaluate() {
        return sensor.getLuminosity() < threshold;
    }
}
package core;

import devices.Sensors.LightSensor;

/**
 * Condition: Light above threshold
 */
public class HighLightCondition implements Condition {
    private LightSensor sensor;
    private double threshold;

    public HighLightCondition(LightSensor sensor, double threshold) {
        this.sensor = sensor;
        this.threshold = threshold;
    }

    @Override
    public boolean evaluate() {
        return sensor != null && sensor.getLuminosity() > threshold;
    }
}

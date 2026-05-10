package core;

import devices.Sensors.MotionSensor;

/**
 * Condition: Motion detected
 */
public class MotionCondition implements Condition {
    private final MotionSensor sensor;

    public MotionCondition(MotionSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public boolean evaluate() {
        return sensor != null && sensor.isMotionDetected();
    }
}

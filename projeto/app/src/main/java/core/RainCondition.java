package core;

import devices.Sensors.RainSensor;

public class RainCondition implements Condition {

    private RainSensor sensor;

    public RainCondition(RainSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public boolean evaluate() {
        return sensor.isRaining();
    }
}
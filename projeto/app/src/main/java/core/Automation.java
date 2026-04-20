package core;

import java.util.List;

import devices.Curtain;
import devices.RainSensor;

public class Automation {

    private RainSensor sensor;
    private List<Curtain> curtains;

    public Automation(RainSensor sensor, List<Curtain> curtains) {
        this.sensor = sensor;
        this.curtains = curtains;
    }

    public void checkAndExecute() {
        if (sensor.isRaining()) {
            for (Curtain c : curtains) {
                c.turnOff(); // fecha
            }
        }
    }
}
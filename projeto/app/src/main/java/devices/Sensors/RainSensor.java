package devices.Sensors;

import devices.Sensor;

public final class RainSensor extends Sensor {

    private boolean raining;

    public RainSensor(String id, String name, String brand, String model) {
        super(id, name, brand, model); // sensores normalmente não consomem muito
        this.raining = false;
    }

    public RainSensor(RainSensor other) {
        super(other);
        this.raining = other.raining;
    }

    public void setRaining(boolean raining) 
    {
        this.raining = raining;
    }

    public boolean isRaining() {
        return raining;
    }

    @Override
    public RainSensor clone() {
        return new RainSensor(this);
    }
}
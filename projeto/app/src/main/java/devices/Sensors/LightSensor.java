package devices.Sensors;

import devices.Sensor;

public final class LightSensor extends Sensor {

    private double luminosity;

    public LightSensor(String id, String name, String brand, String model) {
        super(id, name, brand, model);
    }

    public LightSensor(LightSensor other) {
        super(other);
        this.luminosity = other.luminosity;
    }

    public void setLuminosity(double value) {
        this.luminosity = value;
    }

    public double getLuminosity() {
        return luminosity;
    }

    @Override
    public LightSensor clone() {
        return new LightSensor(this);
    }
}
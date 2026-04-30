package devices.Sensors;

import devices.Device;

public final class LightSensor extends Device {

    private double luminosity;

    public LightSensor(String id, String name, String brand, String model) {
        super(id, name, brand, model, 0);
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
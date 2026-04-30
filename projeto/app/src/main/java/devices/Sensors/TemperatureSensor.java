package devices.Sensors;

import devices.Device;

public final class TemperatureSensor extends Device 
{

    private double temperature;

    public TemperatureSensor(String id, String name, String brand, String model) {
        super(id, name, brand, model, 0);
    }

    public TemperatureSensor(TemperatureSensor other) {
        super(other);
        this.temperature = other.temperature;
    }

    public void setTemperature(double t) {
        this.temperature = t;
    }

    public double getTemperature() {
        return temperature;
    }
    
    @Override
    public TemperatureSensor clone() {
        return new TemperatureSensor(this);
    }
}
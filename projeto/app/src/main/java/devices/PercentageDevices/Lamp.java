package devices.PercentageDevices;

import devices.PercentageDevice;

public final class Lamp extends PercentageDevice {

    private int temperatureKelvin;

    public Lamp(String id, String name, String brand, String model, double wattage,
                int brightness, int temperatureKelvin) {
        super(id, name, brand, model, wattage, brightness);
        setTemperatureKelvin(temperatureKelvin);
    }

    public Lamp(Lamp other) {
        super(other);
        this.temperatureKelvin = other.temperatureKelvin;
    }

    public void setBrightness(int brightness) {
        setLevel(brightness);
    }

    public int getBrightness() {
        return getLevel();
    }

    public void setTemperatureKelvin(int temperatureKelvin) {
        if (temperatureKelvin < 2700 || temperatureKelvin > 4000) {
            throw new IllegalArgumentException("A temperatura deve estar entre 2700K e 4000K.");
        }

        this.temperatureKelvin = temperatureKelvin;
    }

    public int getTemperatureKelvin() {
        return temperatureKelvin;
    }

    @Override
    public Lamp clone() {
        return new Lamp(this);
    }
}
package devices;

public final class Lamp extends Device {
    private int brightness;
    private int temperatureKelvin;

    public Lamp(String id, String name, String brand, String model, double wattage,
                int brightness, int temperatureKelvin) {
        super(id, name, brand, model, wattage);
        setBrightness(brightness);
        setTemperatureKelvin(temperatureKelvin);
    }

    public Lamp(Lamp other) {
        super(other);
        this.brightness = other.brightness;
        this.temperatureKelvin = other.temperatureKelvin;
    }

    public void setBrightness(int brightness) {
        if (brightness >= 0 && brightness <= 100) {
            this.brightness = brightness;
        }
    }

    public void setTemperatureKelvin(int temperatureKelvin) {
        if (temperatureKelvin >= 2700 && temperatureKelvin <= 4000) {
            this.temperatureKelvin = temperatureKelvin;
        }
    }

    public int getBrightness() {
        return brightness;
    }

    public int getTemperatureKelvin() {
        return temperatureKelvin;
    }

    @Override
    public Lamp clone() {
        return new Lamp(this);
    }

}

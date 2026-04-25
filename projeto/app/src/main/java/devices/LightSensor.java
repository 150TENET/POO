package devices;

public abstract class LightSensor extends Device {

    private double luminosity;

    public LightSensor(String id, String brand, String model) {
        super(id, brand, model, 0);
    }

    public void setLuminosity(double value) {
        this.luminosity = value;
    }

    public double getLuminosity() {
        return luminosity;
    }

    @Override
    public void turnOn() { setOn(true); }

    @Override
    public void turnOff() { setOn(false); }

    public String getStatus() {
        return "Luminosidade: " + luminosity;
    }
}
package devices;

public class LightSensor extends Device {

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

}
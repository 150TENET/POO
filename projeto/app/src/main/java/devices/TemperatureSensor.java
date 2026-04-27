package devices;

public class TemperatureSensor extends Device 
{

    private double temperature;

    public TemperatureSensor(String id, String brand, String model) {
        super(id, brand, model, 0);
    }

    public void setTemperature(double t) {
        this.temperature = t;
    }

    public double getTemperature() {
        return temperature;
    }

}
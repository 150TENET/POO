package devices;

public abstract class TemperatureSensor extends Device {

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

    @Override
    public void turnOn() { setOn(true); }

    @Override
    public void turnOff() { setOn(false); }

    public String getStatus() {
        return "Temperatura: " + temperature + "°C";
    }
}
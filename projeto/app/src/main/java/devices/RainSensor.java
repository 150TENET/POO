package devices;

public abstract class RainSensor extends Device {

    private boolean raining;

    public RainSensor(String id, String brand, String model) {
        super(id, brand, model, 0); // sensores normalmente não consomem muito
        this.raining = false;
    }

    public void setRaining(boolean raining) {
        this.raining = raining;
    }

    public boolean isRaining() {
        return raining;
    }

    @Override
    public void turnOn() {
        setOn(true);
    }

    @Override
    public void turnOff() {
        setOn(false);
    }

    
    public String getStatus() {
        return raining ? "Está a chover" : "Não está a chover";
    }
}
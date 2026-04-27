package devices;

public final class RainSensor extends Device {

    private boolean raining;

    public RainSensor(String id, String brand, String model) {
        super(id, brand, model, 0); // sensores normalmente não consomem muito
        this.raining = false;
    }

    public RainSensor(RainSensor other) {
        super(other);
        this.raining = other.raining;
    }

    public void setRaining(boolean raining) 
    {
        this.raining = raining;
    }

    public boolean isRaining() {
        return raining;
    }

    @Override
    public RainSensor clone() {
        return new RainSensor(this);
    }
}
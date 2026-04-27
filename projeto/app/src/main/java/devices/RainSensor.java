package devices;

public class RainSensor extends Device {

    private boolean raining;

    public RainSensor(String id, String brand, String model) {
        super(id, brand, model, 0); // sensores normalmente não consomem muito
        this.raining = false;
    }

    public void setRaining(boolean raining) 
    {
        this.raining = raining;
    }

    public boolean isRaining() {
        return raining;
    }

}
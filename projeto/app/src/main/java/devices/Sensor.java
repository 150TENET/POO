package devices;

public abstract non-sealed class Sensor extends Device
{
    
    public Sensor(String id, String name, String brand, String model) {
        super(id, name, brand, model, 0);
    }

    public Sensor(Sensor other) {
        super(other);
    }

}

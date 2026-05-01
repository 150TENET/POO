package devices;

public abstract non-sealed class BinaryDevice extends Device
{

    public BinaryDevice(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public BinaryDevice(BinaryDevice other) {
        super(other);
    }
}
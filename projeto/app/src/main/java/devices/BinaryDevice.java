package devices;

public abstract class BinaryDevice extends Device
{

    public BinaryDevice(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, (int) wattage);    }

    public BinaryDevice(BinaryDevice other) {
        super(other);
    }
}
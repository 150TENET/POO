package devices;

public final class Relay extends Device {

    public Relay(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public Relay(Relay other) {
        super(other);
    }

    @Override
    public Relay clone() {
        return new Relay(this);
    }
}
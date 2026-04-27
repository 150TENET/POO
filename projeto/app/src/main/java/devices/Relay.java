package devices;

public final class Relay extends Device {

    public Relay(String id, String brand, String model, double wattage) {
        super(id, brand, model, wattage);
    }

    public Relay(Relay other) {
        super(other);
    }

    @Override
    public Relay clone() {
        return new Relay(this);
    }
}
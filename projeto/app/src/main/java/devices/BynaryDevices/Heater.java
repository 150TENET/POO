package devices;

public final class Heater extends Device {

    public Heater(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public Heater(Heater other) {
        super(other);
    }

    @Override
    public Heater clone() {
        return new Heater(this);
    }

}
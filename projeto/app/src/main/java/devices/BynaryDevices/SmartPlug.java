package devices;

public final class SmartPlug extends Device {

    public SmartPlug(String id, String name, String brand, String model, double consumption) {
        super(id, name, brand, model, consumption);
    }

    public SmartPlug(SmartPlug other) {
        super(other);
    }

    @Override
    public SmartPlug clone() {
        return new SmartPlug(this);
    }
}
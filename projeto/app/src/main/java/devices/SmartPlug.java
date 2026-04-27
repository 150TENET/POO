package devices;

public final class SmartPlug extends Device {

    public SmartPlug(String id, String brand, String model, double consumption) {
        super(id, brand, model, consumption);
    }

    public SmartPlug(SmartPlug other) {
        super(other);
    }

    @Override
    public SmartPlug clone() {
        return new SmartPlug(this);
    }
}
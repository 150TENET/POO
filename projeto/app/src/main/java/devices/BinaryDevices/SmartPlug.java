package devices.BinaryDevices;

import devices.BinaryDevice;

public final class SmartPlug extends BinaryDevice {

    public SmartPlug(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public SmartPlug(SmartPlug other) {
        super(other);
    }

    @Override
    public SmartPlug clone() {
        return new SmartPlug(this);
    }
}
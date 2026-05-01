package devices.BinaryDevices;

import devices.BinaryDevice;

public final class Dehumidifier extends BinaryDevice {

    public Dehumidifier(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public Dehumidifier(Dehumidifier other) {
        super(other);
    }

    public void turnOnDehumidifier() {
        turnOn();
    }

    public void turnOffDehumidifier() {
        turnOff();
    }

    @Override
    public Dehumidifier clone() {
        return new Dehumidifier(this);
    }
}
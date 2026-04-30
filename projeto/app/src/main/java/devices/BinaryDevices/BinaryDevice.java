package devices.BinaryDevices;

import devices.Device;

public abstract sealed class BinaryDevice extends Device
permits Relay, SmartPlug, Heater, Dehumidifier, AirConditioner {

    public BinaryDevice(String id, String name, String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public BinaryDevice(BinaryDevice other) {
        super(other);
    }
}
package devices.BinaryDevices;

import devices.BinaryDevice;

public final class AirConditioner extends BinaryDevice {

    private int targetTemperature;

    public AirConditioner(String id, String name, String brand, String model, double wattage, int targetTemperature) {
        super(id, name, brand, model, wattage);
        setTargetTemperature(targetTemperature);
    }

    public AirConditioner(AirConditioner other) {
        super(other);
        this.targetTemperature = other.targetTemperature;
    }

    public int getTargetTemperature() {
        return targetTemperature;
    }

    public void setTargetTemperature(int targetTemperature) {
        if (targetTemperature < 16 || targetTemperature > 30) {
            throw new IllegalArgumentException("A temperatura deve estar entre 16ºC e 30ºC.");
        }

        this.targetTemperature = targetTemperature;
    }

    @Override
    public AirConditioner clone() {
        return new AirConditioner(this);
    }
}
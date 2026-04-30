package devices.PercentageDevices;

import devices.Device;

public abstract sealed class PercentageDevice extends Device
permits Blinds, Curtain, GarageDoor, Lamp, Speakers {

    private int level;

    public PercentageDevice(String id, String name, String brand, String model, double wattage, int level) {
        super(id, name, brand, model, wattage);
        setLevel(level);
    }

    public PercentageDevice(PercentageDevice other) {
        super(other);
        this.level = other.level;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 0 || level > 100) {
            throw new IllegalArgumentException("O nível deve estar entre 0 e 100.");
        }

        this.level = level;

        if (level == 0) {
            turnOff();
        } else {
            turnOn();
        }
    }
}
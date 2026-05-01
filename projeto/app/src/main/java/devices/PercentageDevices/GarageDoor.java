package devices.PercentageDevices;

import devices.PercentageDevice;

public final class GarageDoor extends PercentageDevice {

    public GarageDoor(String id, String name, String brand, String model, double wattage, int openness) {
        super(id, name, brand, model, wattage, openness);
    }

    public GarageDoor(GarageDoor other) {
        super(other);
    }

    public int getPosition() {
        return getLevel();
    }

    public void setPosition(int position) {
        setLevel(position);
    }

    public void open() {
        setLevel(100);
    }

    public void close() {
        setLevel(0);
    }

    public void openPartial(int value) {
        setLevel(value);
    }

    @Override
    public GarageDoor clone() {
        return new GarageDoor(this);
    }
}
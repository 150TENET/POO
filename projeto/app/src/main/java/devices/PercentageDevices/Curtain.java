package devices.PercentageDevices;

import devices.PercentageDevice;

public final class Curtain extends PercentageDevice {

    public Curtain(String id, String name, String brand, String model, double wattage, int openness) {
        super(id, name, brand, model, wattage, openness);
    }

    public Curtain(Curtain other) {
        super(other);
    }

    public void setOpenness(int openness) {
        setLevel(openness);
    }

    public int getOpenness() {
        return getLevel();
    }

    public void open() {
        setLevel(100);
    }

    public void close() {
        setLevel(0);
    }

    @Override
    public Curtain clone() {
        return new Curtain(this);
    }
}
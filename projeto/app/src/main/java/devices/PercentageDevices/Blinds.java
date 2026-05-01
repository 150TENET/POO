package devices.PercentageDevices;

import devices.PercentageDevice;

public final class Blinds extends PercentageDevice {

    public Blinds(String id, String name, String brand, String model, double wattage, int opening) {
        super(id, name, brand, model, wattage, opening);
    }

    public Blinds(Blinds other) {
        super(other);
    }

    public void abrir() {
        setLevel(100);
    }

    public void fechar() {
        setLevel(0);
    }

    public void setOpening(int opening) {
        setLevel(opening);
    }

    public int getOpening() {
        return getLevel();
    }

    @Override
    public Blinds clone() {
        return new Blinds(this);
    }
}
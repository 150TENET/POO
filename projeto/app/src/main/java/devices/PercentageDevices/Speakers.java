package devices.PercentageDevices;

import devices.PercentageDevice;

public final class Speakers extends PercentageDevice {

    public Speakers(String id, String name, String brand, String model, double wattage, int volume) {
        super(id, name, brand, model, wattage, volume);
    }

    public Speakers(Speakers other) {
        super(other);
    }

    public void setVolume(int volume) {
        setLevel(volume);
    }

    public int getVolume() {
        return getLevel();
    }

    @Override
    public Speakers clone() {
        return new Speakers(this);
    }
}
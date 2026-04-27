package devices;

public final class Speakers extends Device {
    private int volume;

    public Speakers(String id, String name, String brand, String model, double wattage, int volume) {
        super(id, name, brand, model, wattage);
        setVolume(volume);
    }

    public Speakers(Speakers other) {
        super(other);
        this.volume = other.volume;
    }

    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
        }
    }

    public int getVolume() {
        return volume;
    }

    @Override
    public Speakers clone() {
        return new Speakers(this);
    }

}
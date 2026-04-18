package devices;

public class Speakers extends Device {
    private int volume;

    public Speakers(String id, String brand, String model, double wattage, int volume) {
        super(id, brand, model, wattage);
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

    @Override
    public String toString() {
        return "Speakers{" +
                "volume=" + volume +
                "} " + super.toString();
    }
}
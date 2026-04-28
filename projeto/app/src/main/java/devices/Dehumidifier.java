package devices;

public final class Dehumidifier extends Device {

    public Dehumidifier(String id, String name,String brand, String model, double wattage) {
        super(id, name, brand, model, wattage);
    }

    public Dehumidifier(Dehumidifier other) {
        super(other);
    }

    // Liga o desumidificador
    public void turnOnDehumidifier() {
        turnOn();
    }

    // Desliga o desumidificador
    public void turnOffDehumidifier() {
        turnOff();
    }

    @Override
    public Dehumidifier clone() {
        return new Dehumidifier(this);
    }

   
}
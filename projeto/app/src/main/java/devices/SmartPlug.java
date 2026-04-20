package devices;

public abstract class SmartPlug extends Device {

    public SmartPlug(String id, String brand, String model, double consumption) {
        super(id, brand, model, consumption);
    }

    @Override
    public void turnOn() {
        setOn(true);
    }

    @Override
    public void turnOff() {
        setOn(false);
    }

    public String getStatus() {
        return "SmartPlug " + (isOn() ? "ligado" : "desligado");
    }
}
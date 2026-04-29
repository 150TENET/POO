package devices;

public final class AirConditioner extends Device {

    private int targetTemperature;

    public AirConditioner(String id, String name, String brand, String model, double wattage, int targetTemperature) {
        super(id, name, brand, model, wattage);
        setTargetTemperature(targetTemperature);
    }

    public AirConditioner(AirConditioner other) {
        super(other);
        this.targetTemperature = other.targetTemperature;
    }

    // 🔹 Getter
    public int getTargetTemperature() {
        return targetTemperature;
    }

    // 🔹 Setter com validação
    public void setTargetTemperature(int targetTemperature) {
        if (targetTemperature >= 16 && targetTemperature <= 30) {
            this.targetTemperature = targetTemperature;
        }
    }

    @Override
    public AirConditioner clone() {
        return new AirConditioner(this);
    }

}

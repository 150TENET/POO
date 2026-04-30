package devices.Sensors;

import devices.Device;

public final class HumiditySensor extends Device {

    // valor de humidade em percentagem (0 a 100)
    private double humidity;

    public HumiditySensor(String id, String name, String brand, String model) {
        super(id, name, brand, model, 0); // sensores não consomem energia relevante
        this.humidity = 0.0;
    }

    public HumiditySensor(HumiditySensor other) {
        super(other);
        this.humidity = other.humidity;
    }

    // 🔹 Getter
    public double getHumidity() {
        return humidity;
    }

    // 🔹 Setter com validação
    public void setHumidity(double humidity) {
        if (humidity >= 0 && humidity <= 100) {
            this.humidity = humidity;
        }
    }

    // 🔹 Método útil para automações
    public boolean isAbove(double value) {
        return this.humidity > value;
    }

    public boolean isBelow(double value) {
        return this.humidity < value;
    }

    @Override
    public HumiditySensor clone() {
        return new HumiditySensor(this);
    }
}
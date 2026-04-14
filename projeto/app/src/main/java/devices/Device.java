package devices;

import java.io.Serializable;

public abstract class Device implements Serializable {
    private String id;
    private String brand;
    private String model;
    private double wattage;
    private boolean state;

    public Device(String id, String brand, String model, double wattage) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.wattage = wattage;
        this.state = false;
    }

    public Device(Device other) {
        this.id = other.id;
        this.brand = other.brand;
        this.model = other.model;
        this.wattage = other.wattage;
        this.state = other.state;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getWattage() {
        return wattage;
    }

    public boolean getState() {
        return state;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setWattage(double wattage) {
        if (wattage >= 0) {
            this.wattage = wattage;
        }
    }

    // Operações
    public void turnOn() {
        this.state = true;
    }

    public void turnOff() {
        this.state = false;
    }

    public void switchState() {
        this.state = !this.state;
    }

<<<<<<< HEAD
    @Override
    public String toString() {
        return "Device{" +
                "id='" + id + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", wattage=" + wattage +
                ", state=" + state +
                '}';
    }

    public abstract Device clone();
=======
>>>>>>> refs/remotes/origin/main
}
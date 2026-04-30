package devices;

import java.io.Serializable;

import devices.BinaryDevices.BinaryDevice;
import devices.PercentageDevices.PercentageDevice;

public abstract sealed class Device implements Serializable
permits BinaryDevice, PercentageDevice {

    private String id;
    private String name;
    private String brand;
    private String model;
    private double wattage;
    private boolean state;

    public Device(String id, String name, String brand, String model, double wattage) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.model = model;
        setWattage(wattage);
        this.state = false;
    }

    public Device(Device other) {
        this.id = other.id;
        this.name = other.name;
        this.brand = other.brand;
        this.model = other.model;
        this.wattage = other.wattage;
        this.state = other.state;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setWattage(double wattage) {
        if (wattage < 0) {
            throw new IllegalArgumentException("A potência não pode ser negativa.");
        }

        this.wattage = wattage;
    }

    public void turnOn() {
        this.state = true;
    }

    public void turnOff() {
        this.state = false;
    }

    public void switchState() {
        this.state = !this.state;
    }

    @Override
    public abstract Device clone();
}
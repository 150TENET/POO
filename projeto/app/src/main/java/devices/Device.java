package devices;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Base class for all DomusControl devices.
 * Includes activation tracking (count + total on-time in minutes) for Tier 2 statistics.
 */
public abstract class Device implements Serializable, Cloneable {

    private String id;
    private String name;
    private String brand;
    private String model;
    private int wattage;
    private boolean state;

    // --- Tier 2: usage tracking ---
    private int activationCount;           // number of times turned ON
    private long totalOnTimeMinutes;       // cumulative minutes device was ON
    private LocalDateTime lastTurnedOn;    // null when device is OFF

    protected Device(String id, String name, String brand, String model, int wattage) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.model = model;
        this.wattage = wattage;
        this.state = false;
        this.activationCount = 0;
        this.totalOnTimeMinutes = 0;
        this.lastTurnedOn = null;
    }

    // Copy constructor
    protected Device(Device other) {
        this.id = other.id;
        this.name = other.name;
        this.brand = other.brand;
        this.model = other.model;
        this.wattage = other.wattage;
        this.state = other.state;
        this.activationCount = other.activationCount;
        this.totalOnTimeMinutes = other.totalOnTimeMinutes;
        this.lastTurnedOn = other.lastTurnedOn;
    }

    // --- State management ---

    public void turnOn() {
        if (!this.state) {
            this.state = true;
            this.activationCount++;
            this.lastTurnedOn = LocalDateTime.now();
        }
    }

    public void turnOff() {
        if (this.state) {
            this.state = false;
            if (this.lastTurnedOn != null) {
                long minutes = ChronoUnit.MINUTES.between(this.lastTurnedOn, LocalDateTime.now());
                this.totalOnTimeMinutes += minutes;
                this.lastTurnedOn = null;
            }
        }
    }

    public void switchState() {
        if (this.state) {
            turnOff();
        } else {
            turnOn();
        }
    }

    public boolean getState() { return state; }

    // --- Statistics getters ---

    public int getActivationCount() { return activationCount; }

    public long getTotalOnTimeMinutes() {
        // If currently ON, include current session
        if (state && lastTurnedOn != null) {
            return totalOnTimeMinutes + ChronoUnit.MINUTES.between(lastTurnedOn, LocalDateTime.now());
        }
        return totalOnTimeMinutes;
    }

    // --- Basic getters/setters ---

    public String getId()    { return id; }
    public String getName()  { return name; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getWattage()  { return wattage; }

    public void setId(String id)        { this.id = id; }
    public void setName(String name)    { this.name = name; }
    public void setBrand(String brand)  { this.brand = brand; }
    public void setModel(String model)  { this.model = model; }
    public void setWattage(int wattage) { this.wattage = wattage; }

    public abstract Device clone();

    @Override
    public String toString() {
        return name + " (" + (state ? "ON" : "OFF") + ") | Activações: " + activationCount
                + " | Tempo ligado: " + getTotalOnTimeMinutes() + " min";
    }
}
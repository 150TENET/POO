package devices;

public abstract class Device 
{
    private String id;
    private String brand;
    private String model;
    private boolean state;
    private double wattage;

    // Construtor

    public Device(String id, String brand, String model, double wattage) 
    {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.wattage = wattage;
        this.state = false;
    }

    //Setters e Getters

    public void setId(String id)           { this.id = id; }
    public void setBrand(String brand)     { this.brand = brand; }
    public void setModel(String model)     { this.model = model; }
    public void setWattage(double wattage) { this.wattage = wattage; }
    
    public String getId()                  { return id; }
    public String getBrand()               { return brand; }
    public String getModel()               { return model; }
    public double getWattage()             { return wattage; }
    public boolean getState()              { return state; }

    //Ligar e Desligar
    public void switchState() { this.state = !this.state; } 

    @Override
    public String toString() {
        return "[" + id + "] " + brand + " " + model + " | " + getState();
    }
}
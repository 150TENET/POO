package devices;

public class Lamp extends Device 
{
    private int brightness;
    private int temperatureKelvin;

    // Construtor

    public Lamp(String id, String brand, String model, double wattage, int brightness, int temperatureKelvin) 
    {
        super(id, brand, model, wattage);
        this.brightness = brightness;
        this.temperatureKelvin = temperatureKelvin;
    }

    // Setters e Getters

    public void setBrightness(int i) 
    {
        if (i >= 0 && i <= 100) this.brightness = i;
    }
    public void setTemperatureKelvin(int kelvin) 
    {
        if (kelvin >= 2700 && kelvin <= 4000) this.temperatureKelvin = kelvin;
    }

    public int getBrightness() { return brightness; }
    public int getTemperatureKelvin() { return temperatureKelvin; }

    // @Override
    // public String getState() 
    // {
    //     if (!isLigado()) return "Desligada";
    //     return "Ligada | " + brightness + "% | " + temperatureKelvin + "K";
    // }
}
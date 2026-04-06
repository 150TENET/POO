package devices;

public class Speakers extends Device 
{
    private int volume;

    public Speakers(String id, String marca, String modelo, double consumoHora, int volume) 
    {
        super(id, marca, modelo, consumoHora);
        this.volume = volume;
    }

    // Setters e Getters

    public void setVolume(int v) 
    {
        if (v >= 0 && v <= 100) this.volume = v;
    }

    public int getVolume() { return volume; }


}
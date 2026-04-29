package devices;

public final class Curtain extends Device 
{

    private int openness; 

    public Curtain(String id, String name, String brand, String model, double consumption) 
    {
        super(id, name, brand, model, consumption);
        this.openness = 0;
    }

    public Curtain(Curtain other) 
    {
        super(other);
        this.openness = other.openness;
    }

    public void setOpenness(int value) 
    {
        if (value > 0 && value <= 100) 
        {
            this.openness = value;
            turnOn();
        }
        else if (value == 0) 
        {
            this.openness = 0;
            turnOff();
        }
    }

    public int getOpenness() {return openness;}

    @Override
    public Curtain clone() 
    {
        return new Curtain(this);
    }
    
}
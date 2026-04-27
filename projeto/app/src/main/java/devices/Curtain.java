package devices;

public class Curtain extends Device 
{

    private int openness; 

    public Curtain(String id, String brand, String model, double consumption) 
    {
        super(id, brand, model, consumption);
        this.openness = 0;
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


    
}
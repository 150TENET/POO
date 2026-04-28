package devices;

public final class GarageDoor extends Device 
{

    // 0 totalmente fechada
    // 100 totalmente aberta

    private int openness;

    public GarageDoor (String id, String name, String brand, String model, double wattage, int openness) {
        super(id, name, brand, model, wattage);
        //setOpenness(openness);
    }

    public GarageDoor (GarageDoor other) {
        super(other);
        this.openness = other.openness;
    }

        //getter
    public int getPosition() {
        return openness;
    }

    //setter

    public void setPosition (int position) {
        if (position >= 0 && position <= 100) {
            this.openness = position;
            if (position == 0) {
                turnOff();
            } else {
                turnOn();
            }
        }
    }

    public void open() {
        setPosition(100);
    }

    public void close() {
        setPosition(0);
    }


    public void openPartial (int value) {
        setPosition(value);
    }

    @Override
    
    public GarageDoor clone() {
        return new GarageDoor(this);    
    }

}
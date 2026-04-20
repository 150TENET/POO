package devices;

public class Curtain extends Device {

    private int openness; 

    public Curtain(String id, String brand, String model, double consumption) {
        super(id, brand, model, consumption);
        this.openness = 0;
    }

    public void setOpenness(int value) {
        if (value >= 0 && value <= 100) {
            this.openness = value;
            setOn(value > 0);
        }
    }

    public int getOpenness() {
        return openness;
    }

    @Override
    public void turnOn() {
        setOpenness(100);
    }

    @Override
    public void turnOff() {
        setOpenness(0);
    }

    public String getStatus() {
        return "Cortina aberta a " + openness + "%";
    }

    @Override
    public Device clone() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
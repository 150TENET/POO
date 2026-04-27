package devices;

public final class Blinds extends Device 
{
    private int opening;

    public Blinds(String id, String name, String brand, String model, double wattage, int opening) {
        super(id, name, brand, model, wattage);
        setOpening(opening);
    }

    public Blinds(Blinds other) {
        super(other);
        this.opening = other.opening;
    }

    public void abrir() {
        this.opening = 100;
    }

    public void fechar() {
        this.opening = 0;
    }

    public void setOpening(int opening) {
        if (opening >= 0 && opening <= 100) {
            this.opening = opening;
        }
    }

    public int getOpening() {
        return opening;
    }

    @Override
    public Blinds clone() 
    {
        return new Blinds(this);
    }

}
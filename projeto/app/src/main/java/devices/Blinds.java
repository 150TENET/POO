package devices;

public class Blinds extends Device 
{
    private int opening; // 0 = fechada, 100 = aberta

    public Blinds(String id, String marca, String modelo, double consumoHora, int opening) {
        super(id, marca, modelo, consumoHora);
        this.opening = opening;
    }

    public void abrir()  { this.opening = 100; }
    public void fechar() { this.opening = 0; }

    // Setters e Getters

    public void setOpening(int o) 
    {
        if (o >= 0 && o <= 100) this.opening = o;
    }
    public int getOpening() { return opening; }


}
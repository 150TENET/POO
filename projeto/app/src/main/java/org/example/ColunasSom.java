package org.example;

public class ColunasSom extends Dispositivo {
    private int volume;

    public ColunasSom(String id, String marca, String modelo, double consumoHora) {
        super(id, marca, modelo, consumoHora);
        this.volume = 50;
    }

    public void setVolume(int v) {
        if (v >= 0 && v <= 100) this.volume = v;
    }
    public int getVolume() { return volume; }

    @Override
    public String getEstado() {
        if (!isLigado()) return "Desligada";
        return "Ligada | Volume: " + volume + "%";
    }
}
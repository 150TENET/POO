package org.example;

public class Lampada extends Dispositivo {
    private int intensidade;
    private int corKelvin;

    public Lampada(String id, String marca, String modelo, double consumoHora) {
        super(id, marca, modelo, consumoHora);
        this.intensidade = 100;
        this.corKelvin = 3000;
    }

    public void setIntensidade(int i) {
        if (i >= 0 && i <= 100) this.intensidade = i;
    }

    public void setCor(int kelvin) {
        if (kelvin >= 2700 && kelvin <= 4000) this.corKelvin = kelvin;
    }

    @Override
    public String getEstado() {
        if (!isLigado()) return "Desligada";
        return "Ligada | " + intensidade + "% | " + corKelvin + "K";
    }
}
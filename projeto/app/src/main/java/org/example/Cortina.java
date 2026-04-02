package org.example;

public class Cortina extends Dispositivo {
    private int abertura; // 0 = fechada, 100 = aberta

    public Cortina(String id, String marca, String modelo, double consumoHora) {
        super(id, marca, modelo, consumoHora);
        this.abertura = 0;
    }

    public void abrir()  { this.abertura = 100; }
    public void fechar() { this.abertura = 0; }
    public void setAbertura(int a) {
        if (a >= 0 && a <= 100) this.abertura = a;
    }
    public int getAbertura() { return abertura; }

    @Override
    public String getEstado() {
        if (!isLigado()) return "Desligada";
        return "Abertura: " + abertura + "%";
    }
}
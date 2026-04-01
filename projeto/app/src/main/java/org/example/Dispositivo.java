package org.example;

public abstract class Dispositivo {
    private String id;
    private String marca;
    private String modelo;
    private double consumoHora;
    private boolean ligado;

    public Dispositivo(String id, String marca, String modelo, double consumoHora) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.consumoHora = consumoHora;
        this.ligado = false;
    }

    public void ligar()    { this.ligado = true; }
    public void desligar() { this.ligado = false; }
    public boolean isLigado()      { return ligado; }
    public String getId()          { return id; }
    public String getMarca()       { return marca; }
    public String getModelo()      { return modelo; }
    public double getConsumoHora() { return consumoHora; }

    public abstract String getEstado();

    @Override
    public String toString() {
        return "[" + id + "] " + marca + " " + modelo + " | " + getEstado();
    }
}
package org.example;

public class Rele extends Dispositivo {

    public Rele(String id, String marca, String modelo, double consumoHora) {
        super(id, marca, modelo, consumoHora);
    }

    @Override
    public String getEstado() {
        return isLigado() ? "Ligado" : "Desligado";
    }
}
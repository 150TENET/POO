package org.example;

import java.util.ArrayList;
import java.util.List;

public class Divisao {
    private String id;
    private String nome;
    private List<Dispositivo> dispositivos;

    public Divisao(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.dispositivos = new ArrayList<>();
    }

    public void adicionarDispositivo(Dispositivo d) { dispositivos.add(d); }
    public List<Dispositivo> getDispositivos()      { return dispositivos; }
    public String getId()                           { return id; }
    public String getNome()                         { return nome; }
    public int numDispositivos()                    { return dispositivos.size(); }

    @Override
    public String toString() {
        return nome + " (" + dispositivos.size() + " dispositivos)";
    }
}
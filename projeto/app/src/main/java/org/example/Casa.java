package org.example;

import java.util.ArrayList;
import java.util.List;

public class Casa {
    private String id;
    private String morada;
    private List<Divisao> divisoes;

    public Casa(String id, String morada) {
        this.id = id;
        this.morada = morada;
        this.divisoes = new ArrayList<>();
    }

    public void adicionarDivisao(Divisao d) { divisoes.add(d); }
    public List<Divisao> getDivisoes()      { return divisoes; }
    public String getId()                   { return id; }
    public String getMorada()               { return morada; }

    @Override
    public String toString() {
        return morada + " (" + divisoes.size() + " divisões)";
    }
}
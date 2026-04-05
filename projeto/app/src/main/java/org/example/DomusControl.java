package org.example;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DomusControl implements Serializable {

    private static final String FICHEIRO = "domuscontrol.dat";

    private List<Utilizador> utilizadores = new ArrayList<>();
    private List<Casa> casas = new ArrayList<>();
    private LocalDateTime tempoSimulado = LocalDateTime.now();

    // Utilizadores
    public void adicionarUtilizador(Utilizador u) {
        utilizadores.add(u);
    }

    public Utilizador getUtilizador(String id) {
        return utilizadores.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<Utilizador> getUtilizadores() {
        return utilizadores;
    }

    // Casas
    public void adicionarCasa(Casa c) {
        casas.add(c);
    }

    public Casa getCasa(String id) {
        return casas.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<Casa> getCasas() {
        return casas;
    }

    // Tempo simulado 
    public LocalDateTime getTempo() {
        return tempoSimulado;
    }

    public void avancarTempo(int minutos) {
        tempoSimulado = tempoSimulado.plusMinutes(minutos);
        System.out.println(" Tempo avançado para: " + tempoSimulado);
    }

}


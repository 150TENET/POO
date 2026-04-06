package core;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import place.*;
import user.*;


public class DomusControl implements Serializable {

    private static final String FICHEIRO = "domuscontrol.dat";

    private List<User> utilizadores = new ArrayList<>();
    private List<House> casas = new ArrayList<>();
    private LocalDateTime tempoSimulado = LocalDateTime.now();

    // Utilizadores
    public void adicionarUtilizador(User u) {
        utilizadores.add(u);
    }

    public User getUtilizador(String id) {
        return utilizadores.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<User> getUtilizadores() {
        return utilizadores;
    }

    // Casas
    public void adicionarCasa(House c) {
        casas.add(c);
    }

    public House getCasa(String id) {
        return casas.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<House> getCasas() {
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


package org.example;

import java.util.ArrayList;
import java.util.List;

public class UtilizadorComum extends Utilizador {
    private List<String> cenarios;

    public UtilizadorComum(String id, String nome, String email, String password) {
        super(id, nome, email, password);
        this.cenarios = new ArrayList<>();
    }

    public void criarCenario(String nomeCenario) {
        cenarios.add(nomeCenario);
    }

    public List<String> getCenarios() { return cenarios; }

    @Override
    public String getTipo() { return "Utilizador Comum"; }
}

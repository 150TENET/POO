package org.example;

public class Administrador extends Utilizador {

    public Administrador(String id, String nome, String email, String password) {
        super(id, nome, email, password);
    }

    public Casa criarCasa(String id, String morada) {
        Casa c = new Casa(id, morada);
        adicionarCasa(c);
        return c;
    }

    public Divisao criarDivisao(Casa casa, String id, String nome) {
        Divisao d = new Divisao(id, nome);
        casa.adicionarDivisao(d);
        return d;
    }

    public void adicionarDispositivo(Divisao divisao, Dispositivo dispositivo) {
        divisao.adicionarDispositivo(dispositivo);
    }

    @Override
    public String getTipo() { return "Administrador"; }
}
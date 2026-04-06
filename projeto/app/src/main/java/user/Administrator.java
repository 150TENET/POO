package user;

import place.*;
import devices.*;

public class Administrator extends User 
{

    public Administrator(String id, String nome, String email, String password) {
        super(id, nome, email, password);
    }

    public House criarCasa(String id, String morada) {
        House c = new House(id, morada);
        adicionarCasa(c);
        return c;
    }

    public Room criarDivisao(House casa, String id, String nome) {
        Room d = new Room(id, nome);
        casa.adicionarDivisao(d);
        return d;
    }

    public void adicionarDispositivo(Room divisao, Device dispositivo) {
        divisao.adicionarDispositivo(dispositivo);
    }

    @Override
    public String getTipo() { return "Administrador"; }
}
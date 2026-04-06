package user;

import place.*;

import java.util.ArrayList;
import java.util.List;

public abstract class User {
    private String id;
    private String nome;
    private String email;
    private String password;
    private List<House> casas;

    public User(String id, String nome, String email, String password) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.casas = new ArrayList<>();
    }

    public void adicionarCasa(House c) { casas.add(c); }
    public List<House> getCasas()      { return casas; }
    public String getId()             { return id; }
    public String getNome()           { return nome; }
    public String getEmail()          { return email; }

    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (" + getTipo() + ")";
    }
}
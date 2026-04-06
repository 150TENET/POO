package user;

import java.util.ArrayList;
import java.util.List;

public class StandardUser extends User {
    private List<String> cenarios;

    public StandardUser(String id, String nome, String email, String password) {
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

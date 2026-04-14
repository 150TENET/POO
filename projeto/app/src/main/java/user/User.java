package user;

import place.*;

import java.util.ArrayList;
import java.util.List;

public class User 
{
    private String nome;
    private String email;
    private String password;
    private List<House> houses; //considerar mudar para string de ids de casas

    public User(String email, String password) 
    {
        this.email = email;
        this.password = password;
        this.houses = new ArrayList<>();
    }

    // Setters e Getters

    public void setNome(String nome)         { this.nome = nome; }
    public void setEmail(String email)       { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    public String getNome()                  { return nome; }
    public String getEmail()                 { return email; }
    public String getPassword()              { return password; }
    public List<House> getHouses()           { return houses; }

    public void addHouse(House house)        { houses.add(house); }
    public void removeHouse(House house)     { houses.remove(house); } 

    public boolean login(String email, String password) 
    {
        return this.email.equals(email) && this.password.equals(password);
    }

    public String getTipo()
    {
        return "Utilizador";

    }


}
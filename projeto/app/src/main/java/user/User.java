package user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import place.House;

public abstract class User implements Serializable {
    private String name;
    private String email;
    private String password;
    private List<House> houses;

    public User(String email, String password) {
        this.name = "";
        this.email = email;
        this.password = password;
        this.houses = new ArrayList<>();
    }

    public User(User other) {
        this.name = other.name;
        this.email = other.email;
        this.password = other.password;
        this.houses = new ArrayList<>();

        for (House h : other.houses) {
            this.houses.add(h.clone());
        }
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public List<House> getHouses() {
        List<House> copy = new ArrayList<>();

        for (House h : this.houses) {
            copy.add(h.clone());
        }

        return copy;
    }

    public void addHouse(House house) {
        if (house != null) {
            this.houses.add(house.clone());
        }
    }

    public void removeHouse(House house) {
        this.houses.remove(house);
    }

    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public abstract String getType();

    public abstract User clone();
}
package user;

import java.io.Serializable;
import java.util.Map;
import java.util.HashMap;

import place.House;

public class User implements Serializable 
{
    private String name;
    private String email;
    private String password;
    private final Map<String, House> housesMap;

    public User(String email, String password) 
    {
        this.name = "";
        this.email = email;
        this.password = password;
        this.housesMap = new HashMap<>();
    }

    public User(User other) 
    {
        this.name = other.name;
        this.email = other.email;
        this.password = other.password;
        this.housesMap = new HashMap<>();

        for (House h : other.housesMap.values()) {
            this.housesMap.put(h.getId(), h.clone());
        }
    }

    // Setters
    public void setName(String name)            {this.name = name;}
    public void setEmail(String email)          {this.email = email;}
    public void setPassword(String password)    {this.password = password;}

    // Getters
    public String getName()                     {return name;}
    public String getEmail()                    {return email;} 
    public String getPassword()                 {return password;}


    // Houses

    public void addHouse(House house) 
    {
        if (house != null) {
            this.housesMap.put(house.getId(), house.clone());
        }
    }

    public void removeHouse(House house) {
        this.housesMap.remove(house.getId());
    }

    public int getHouseCount() 
    {
        return this.housesMap.size();
    }

    public void listHouses(int numberHouses) 
    {
        if (housesMap.isEmpty()) 
        {
            System.out.println("Nenhuma casa associada a este utilizador.");
        } 
        else 
        {
            int count = 1;
            for (House h : housesMap.values()) 
            {
                System.out.println("- " + count + ": " + h.getAddress());
                count++;
                if (count >= numberHouses) 
                {
                    break;
                }
            }
        }
    }


    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public User clone() 
    {
        return new User(this);
    }

}
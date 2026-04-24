package user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.Set;
import java.util.HashSet;


import place.House;

public class User implements Serializable 
{
    private String name;
    private String email;
    private String password;
    private final Set<String> housesSet;

    public User(String email, String password) 
    {
        this.name = "";
        this.email = email;
        this.password = password;
        this.housesSet = new HashSet<>();
    }

    public User(User other) 
    {
        this.name = other.name;
        this.email = other.email;
        this.password = other.password;
        this.housesSet = new HashSet<>();

        for (String houseId : other.housesSet) 
        {
            this.housesSet.add(houseId);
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
            this.housesSet.add(house.getId());
        }
    }

    public void removeHouse(House house) {
        this.housesSet.remove(house.getId());
    }

    public int getHouseCount() 
    {
        return this.housesSet.size();
    }

    public ArrayList<String> listHouses() 
    {
        ArrayList<String> houseList = new ArrayList<>(housesSet);
        if (housesSet.isEmpty()) 
        {
            return houseList;
        } 
        else 
        {
            for (String houseId : housesSet) 
            {
                houseList.add (houseId);    
            }
            houseList.sort(String::compareTo);
            return houseList;
        }
    }

    public String getHouseByIndex(int index)
    {
        if (index < 1 || index > this.housesSet.size())
        {
            return null;
        }

        List<String> orderedHouseIds = new ArrayList<>(housesSet);
        orderedHouseIds.sort(String::compareTo);
        return orderedHouseIds.get(index - 1);
    }


    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public User clone() 
    {
        return new User(this);
    }

}
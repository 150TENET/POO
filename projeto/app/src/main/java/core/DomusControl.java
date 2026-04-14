package core;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;

import java.util.Map;
import java.util.HashMap;

import java.time.LocalDateTime;

import java.util.Hashtable;
import java.util.ArrayList;
import java.util.List;

import place.*;
import user.*;


public class DomusControl implements Serializable 
{
    private Map<String, User> usersMap = new HashMap<>();
    private Map<String, House> housesMap = new HashMap<>();

    private LocalDateTime tempoSimulado = LocalDateTime.now();

    //  File

    public void saveStateFile(String filename) throws Exception
    {
        FileOutputStream fos = new FileOutputStream(filename);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(this);
        oos.flush();
        oos.close();
    }

    public static DomusControl loadStateFile(String filename) throws Exception
    {
        FileInputStream fis = new FileInputStream(filename);
        ObjectInputStream ois = new ObjectInputStream(fis);
        DomusControl dc = (DomusControl) ois.readObject();
        ois.close();
        return dc;
    }

    // usersHashTable

    public void createStandardUser(String email, String password) 
    {
        StandardUser u = new StandardUser(email, password);
        usersMap.put(u.getEmail(), u);
    }

    public User getUser(String id) 
    {
        return usersMap.get(id);
    }

    // housesHashTable

    public void createHouse(String morada) 
    {
        House c = new House(morada);
        housesMap.put(c.getAddress(), c);
    }

    public House getHouse(String id) 
    {
        return housesMap.get(id);
    }
    
    public void associateHouseToUser(String userId, String houseId) 
    {
        User u = usersMap.get(userId);
        House h = housesMap.get(houseId);
        if (u != null) 
        {
            //u.adicionarCasa(h);
        }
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


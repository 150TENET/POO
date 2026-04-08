package core;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;


import java.util.Hashtable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import place.*;
import user.*;


public class DomusControl implements Serializable 
{
    private Hashtable<String, User> usersHashTable = new Hashtable<>();
    private Hashtable<String, House> housesHashTable = new Hashtable<>();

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
        usersHashTable.put(u.getId(), u);
    }

    public User getUser(String id) 
    {
        return usersHashTable.get(id);
    }

    // housesHashTable

    public void createHouse(String id, String morada) 
    {
        House c = new House(id, morada);
        housesHashTable.put(c.getId(), c);
    }

    public House getHouse(String id) 
    {
        return housesHashTable.get(id);
    }
    
    public void associateHouseToUser(String userId, String houseId) 
    {
        User u = usersHashTable.get(userId);
        House h = housesHashTable.get(houseId);
        if (u != null) 
        {
            u.adicionarCasa(h);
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


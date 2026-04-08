package core;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import place.*;
import user.*;


public class DomusControl implements Serializable 
{
    private List<User> users = new ArrayList<>();
    private List<House> houses = new ArrayList<>();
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

    // users
    public void adicionarUtilizador(User u) {
        users.add(u);
    }

    public User getUtilizador(String id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<User> getusers() {
        return users;
    }

    // houses
    public void adicionarCasa(House c) {
        houses.add(c);
    }

    public House getCasa(String id) {
        return houses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<House> gethouses() {
        return houses;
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


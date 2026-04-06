package place;

import devices.*;

import java.util.ArrayList;
import java.util.List;

public class Room 
{
    private String id;
    private String nome;
    private List<Device> dispositivos;

    public Room(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.dispositivos = new ArrayList<>();
    }

    public void adicionarDispositivo(Device d) { dispositivos.add(d); }
    public List<Device> getDispositivos()      { return dispositivos; }
    public String getId()                           { return id; }
    public String getNome()                         { return nome; }
    public int numDispositivos()                    { return dispositivos.size(); }

    @Override
    public String toString() {
        return nome + " (" + dispositivos.size() + " dispositivos)";
    }
}
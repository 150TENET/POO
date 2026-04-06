package place;

import java.util.ArrayList;
import java.util.List;

public class House 
{
    private String id;
    private String morada;
    private List<Room> divisoes;

    public House(String id, String morada) {
        this.id = id;
        this.morada = morada;
        this.divisoes = new ArrayList<>();
    }

    public void adicionarDivisao(Room d) { divisoes.add(d); }
    public List<Room> getDivisoes()      { return divisoes; }
    public String getId()                   { return id; }
    public String getMorada()               { return morada; }

    @Override
    public String toString() {
        return morada + " (" + divisoes.size() + " divisões)";
    }
}
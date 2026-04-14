package place;

import java.util.ArrayList;
import java.util.List;

public class House 
{
    private String address;
    private List<Room> rooms;

    public House(String address) 
    {
        this.address = address;
        this.rooms = new ArrayList<>();
    }

    // Setters e Getters

    public void setAddress(String address)  { this.address = address; }

    public String getAddress()              { return address; }

    public void addRoom(Room room)          { rooms.add(room); }
    public void removeRoom(Room room)       { rooms.remove(room); }



}
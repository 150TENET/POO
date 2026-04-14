package place;

import java.util.ArrayList;
import java.util.List;

public class House 
{
    private String address;
    private List<Room> rooms;
    private String adminID;
    private List<String> usersIDs;

    public House(String address) 
    {
        this.address = address;
        this.rooms = new ArrayList<>();
        this.adminID = null;
        this.usersIDs = new ArrayList<>();
    }

    // Setters e Getters

    public void setAddress(String address)  { this.address = address; }
    public void setAdminID(String adminID)  { this.adminID = adminID; }

    public String getAddress()              { return address; }
    public String getAdminID()              { return adminID; }

    public void addRoom(Room room)          { rooms.add(room); }
    public void removeRoom(Room room)       { rooms.remove(room); }


    public boolean isAdmin(String userID)   { return userID.equals(adminID); }

    public void addUser(String userID)      { usersIDs.add(userID); }
    public void removeUser(String userID)   { usersIDs.remove(userID); }
    public boolean isUser(String userID)    { return usersIDs.contains(userID); }
    


}
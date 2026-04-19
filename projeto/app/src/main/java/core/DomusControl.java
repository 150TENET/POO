package core;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import devices.Device;
import place.House;
import place.Room;
import user.StandardUser;
import user.User;

public class DomusControl implements Serializable 
{
    private final Map<String, User> usersMap;
    private final Map<String, House> housesMap;

    private transient String currentUserEmail;

    private LocalDateTime simulatedTime;

    public DomusControl() 
    {
        this.usersMap = new HashMap<>();
        this.housesMap = new HashMap<>();
        this.simulatedTime = LocalDateTime.now();
    }

    // File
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

    // Current User

    public String getCurrentUser() 
    {
        return currentUserEmail;
    }

    public void setCurrentUser(User user) 
    {
        this.currentUserEmail = (user == null) ? null : user.getEmail();
    }

    public void setCurrentUser(String email) 
    {
        if (usersMap.containsKey(email)) 
        {
            this.currentUserEmail = email;
        }
        else 
        {
            this.currentUserEmail = null;
            System.out.println("[DomusControl] Attempted to set current user to non-existent email: " + email);
        }
    }


    // Users

    public void createStandardUser(String email, String password) 
    {
        StandardUser user = new StandardUser(email, password);
        this.usersMap.put(user.getEmail(), user);
    }

    public boolean hasUser(String email) 
    {
        return this.usersMap.containsKey(email);
    }

    public User getUser(String email) 
    {
        User u = this.usersMap.get(email);
        return (u == null) ? null : u.clone();
    }

    // Houses
    public House createHouse(String id, String address, String adminID) 
    {
        House house = new House(id, address, adminID);
        this.housesMap.put(house.getId(), house);
        return house.clone();
    }

    public boolean hasHouse(String id) 
    {
        return this.housesMap.containsKey(id);
    }

    public House getHouse(String id) 
    {
        House h = this.housesMap.get(id);
        return (h == null) ? null : h.clone();
    }


    public void associateHouseToUser(String userEmail, String houseId) {
        User user = this.usersMap.get(userEmail);
        House house = this.housesMap.get(houseId);

        if (user != null && house != null) {
            user.addHouse(house);
        }
    }

    // Rooms
    public void addRoomToHouse(String houseId, String roomId, String roomName) {
        House house = this.housesMap.get(houseId);

        if (house != null) {
            house.addRoom(new Room(roomId, roomName));
        }
    }

    public Room getRoomFromHouse(String houseId, String roomId) {
        House house = this.housesMap.get(houseId);

        if (house == null) {
            return null;
        }

        return house.getRoom(roomId);
    }

    // Devices
    public void addDeviceToRoom(String houseId, String roomId, Device device) {
        House house = this.housesMap.get(houseId);

        if (house != null && device != null) {
            house.addDeviceToRoom(roomId, device);
        }
    }

    public Device getDeviceFromRoom(String houseId, String roomId, String deviceId) {
        House house = this.housesMap.get(houseId);

        if (house == null) {
            return null;
        }

        return house.getDeviceFromRoom(roomId, deviceId);
    }

    public void turnOnDevice(String houseId, String roomId, String deviceId) {
        House house = this.housesMap.get(houseId);

        if (house != null) {
            house.turnOnDeviceInRoom(roomId, deviceId);
        }
    }

    public void turnOffDevice(String houseId, String roomId, String deviceId) {
        House house = this.housesMap.get(houseId);

        if (house != null) {
            house.turnOffDeviceInRoom(roomId, deviceId);
        }
    }

    public void toggleDevice(String houseId, String roomId, String deviceId) {
        House house = this.housesMap.get(houseId);

        if (house != null) {
            house.toggleDeviceInRoom(roomId, deviceId);
        }
    }

    // Simulated time
    public LocalDateTime getSimulatedTime() {
        return simulatedTime;
    }

    public void advanceTime(int minutes) {
        simulatedTime = simulatedTime.plusMinutes(minutes);
        System.out.println("Time advanced to: " + simulatedTime);
    }
}
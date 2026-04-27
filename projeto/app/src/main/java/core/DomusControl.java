package core;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import java.util.UUID;

import devices.*;


import place.House;
import place.Room;
import user.User;

public class DomusControl implements Serializable 
{
    private transient String currentUserEmail;

    private LocalDateTime simulatedTime;

    private Map<String, User> usersMap;
    private Map<String, House> housesMap;

    public DomusControl() 
    {
        this.usersMap = new HashMap<>();
        this.housesMap = new HashMap<>();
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

    public String getCurrentUserString() 
    {
        return currentUserEmail;
    }

    public void setCurrentUser(String email) 
    {
        this.currentUserEmail = email;
    }



    // UsersW

    public void createUser(String email, String password) 
    {
        User user = new User(email, password);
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

    public ArrayList<String> listHousesAddressOfUser(String email) 
    {
        User user = this.usersMap.get(email);
        ArrayList<String> houseAddresses = new ArrayList<>();
        if (user != null) 
        {
            for (String houseId : user.listHouses()) 
            {
                House house = this.housesMap.get(houseId);
                if (house != null) 
                {
                    houseAddresses.add(house.getAddress());
                }
            }
        }
        return houseAddresses;
    }

    // Houses
    public void createHouse(String address, String adminID) 
    {
        String id = UUID.randomUUID().toString();
        House house = new House(id, address, adminID);
        this.housesMap.put(id, house);
        associateHouseToUser(adminID, id);
    }

    public boolean hasHouse(String id) {
        return this.housesMap.containsKey(id);
    }

    public House getHouse(String id) 
    {
        House h = this.housesMap.get(id);
        return (h == null) ? null : h.clone();
    }

    public String getHouseAddress (String houseId) 
    {
        House h = this.housesMap.get(houseId);
        return (h == null) ? null : h.getAddress();
    }

    public String getHouseAdminId (String houseId) 
    {
        House h = this.housesMap.get(houseId);
        return (h == null) ? null : h.getAdminId();
    }

    public String getHouseNumberOfRooms (String houseId) 
    {
        House h = this.housesMap.get(houseId);
        return (h == null) ? null : String.valueOf(h.getNumberOfRooms());
    }

    public void associateHouseToUser(String userEmail, String houseId) {
        User user = this.usersMap.get(userEmail);
        House house = this.housesMap.get(houseId);

        if (user != null && house != null) 
        {
            user.addHouse(house);
        }
    }

    public String getHouseByIndex(int index, String userEmail)
    {
        User user = this.usersMap.get(userEmail);
        if (user == null) {
            return null;
        }
        return user.getHouseByIndex(index);
    }

    // Rooms

    public void createRoomInHouse(String houseId, String roomName) 
    {
        House house = this.housesMap.get(houseId);

        String roomID = houseId + "_"  + UUID.randomUUID().toString();

        if (house != null) 
        {
            house.addRoom(new Room(roomID, roomName));
        }
    }

    public ArrayList<String> listRoomsInHouse(String houseId) 
    {
        House house = this.housesMap.get(houseId);
        return (house != null) ? house.listRoomsNames() : new ArrayList<>();
    }


    public Room getRoomFromHouse(String houseId, String roomId) {
        House house = this.housesMap.get(houseId);

        if (house == null) {
            return null;
        }

        return house.getRoom(roomId);
    }

    // Devices

    public void createDeviceToRoom(String houseId, String roomId, String deviceName, String deviceType) 
    {
        House house = this.housesMap.get(houseId);

        if (house != null) 
        {
            Device device = createDevice(deviceType, deviceName);

            if (device == null) 
            {
                return;
            }

            house.addDeviceToRoom(roomId, device);
        }
    }

    private Device createDevice(String deviceType, String deviceName) 
    {
        if (deviceType == null) 
        {
            return null;
        }

        String normalizedType = deviceType.trim();
        if (normalizedType.isEmpty()) 
        {
            return null;
        }

        String deviceId = UUID.randomUUID().toString();
        Device device;

        switch (normalizedType.toLowerCase()) 
        {
            case "blinds":
                device = new Blinds(deviceId, deviceName, "","", 0, 0);
                break;
            case "curtain":
                device = new Curtain(deviceId, deviceName,"", "", 0);
                break;
            case "lamp":
                device = new Lamp(deviceId, deviceName,"", "", 0, 0, 2700);
                break;
            case "lightsensor":
                device = new LightSensor(deviceId, deviceName,"", "");
                break;
            case "motionsensor":
                device = new MotionSensor(deviceId, deviceName,"", "");
                break;
            case "rainsensor":
                device = new RainSensor(deviceId, deviceName,"", "");
                break;
            case "relay":
                device = new Relay(deviceId, deviceName,"", "", 0);
                break;
            case "smartplug":
                device = new SmartPlug(deviceId, deviceName,"", "", 0);
                break;
            case "speakers":
                device = new Speakers(deviceId, deviceName,"", "", 0, 0);
                break;
            case "temperaturesensor":
                device = new TemperatureSensor(deviceId, deviceName,"", "");
                break;
            default:
                return null;
        }

        device.setName(normalizedType);
        return device;
    }




    // Simulated time refazer, retirar pritnln
    public LocalDateTime getSimulatedTime() {
        return simulatedTime;
    }

    public void advanceTime(int minutes) {
        simulatedTime = simulatedTime.plusMinutes(minutes);
        System.out.println("Time advanced to: " + simulatedTime);
    }
}
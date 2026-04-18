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

public class DomusControl implements Serializable {
    private Map<String, User> usersMap;
    private Map<String, House> housesMap;

    private LocalDateTime simulatedTime;

    public DomusControl() {
        this.usersMap = new HashMap<>();
        this.housesMap = new HashMap<>();
        this.simulatedTime = LocalDateTime.now();
    }

    // File
    public void saveStateFile(String filename) throws Exception {
        FileOutputStream fos = new FileOutputStream(filename);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(this);
        oos.flush();
        oos.close();
    }

    public static DomusControl loadStateFile(String filename) throws Exception {
        FileInputStream fis = new FileInputStream(filename);
        ObjectInputStream ois = new ObjectInputStream(fis);
        DomusControl dc = (DomusControl) ois.readObject();
        ois.close();
        return dc;
    }

    // Users
    public void createStandardUser(String email, String password) {
        StandardUser user = new StandardUser(email, password);
        this.usersMap.put(user.getEmail(), user);
    }

    public boolean hasUser(String email) {
        return this.usersMap.containsKey(email);
    }

    public User getUser(String email) {
        User u = this.usersMap.get(email);
        return (u == null) ? null : u.clone();
    }

    // Internal use
    public User getUserInternal(String email) {
        return this.usersMap.get(email);
    }

    // Houses
   public House createHouse(String id, String address) {
    House house = new House(id, address);
    this.housesMap.put(house.getId(), house);
    return house.clone();
}

    public boolean hasHouse(String id) {
        return this.housesMap.containsKey(id);
    }

    public House getHouse(String id) {
        House h = this.housesMap.get(id);
        return (h == null) ? null : h.clone();
    }

    // Internal use
    public House getHouseInternal(String id) {
        return this.housesMap.get(id);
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
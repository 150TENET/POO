package core;

import java.io.File;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import devices.BinaryDevices.AirConditioner;
import devices.BinaryDevices.Dehumidifier;
import devices.BinaryDevices.Heater;
import devices.BinaryDevices.Relay;
import devices.BinaryDevices.SmartPlug;
import devices.Device;
import devices.PercentageDevices.Blinds;
import devices.PercentageDevices.Curtain;
import devices.PercentageDevices.GarageDoor;
import devices.PercentageDevices.Lamp;
import devices.PercentageDevices.Speakers;
import devices.Sensors.HumiditySensor;
import devices.Sensors.LightSensor;
import devices.Sensors.MotionSensor;
import devices.Sensors.RainSensor;
import devices.Sensors.TemperatureSensor;
import place.House;
import place.Room;
import user.User;

public class DomusControl implements Serializable 
{
    private transient String currentUserEmail;

    private transient ArrayList<String> devicesTypesList = new ArrayList<>(Arrays.asList(
            "Blinds",
            "Curtain",
            "Lamp",
            "GarageDoor",
            "LightSensor",
            "MotionSensor",
            "RainSensor",
            "TemperatureSensor",
            "HumiditySensor",
            "Relay",
            "SmartPlug",
            "Speakers",
            "Heater",
            "AirConditioner",
            "Dehumidifier"
    ));

    private LocalDateTime simulatedTime;

    private Map<String, User> usersMap;
    private Map<String, House> housesMap;

    public DomusControl() 
    {
        this.usersMap = new HashMap<>();
        this.housesMap = new HashMap<>();
        this.simulatedTime = LocalDateTime.now();
    }

    // // File
    // public void saveStateFile(String filename) throws Exception 
    // {
    //     // Create parent directories if they don't exist
    //     File file = new File(filename);
    //     File parentDir = file.getParentFile();
    //     if (parentDir != null && !parentDir.exists()) {
    //         parentDir.mkdirs();
    //     }
        
    //     try (FileOutputStream fos = new FileOutputStream(filename);
    //          ObjectOutputStream oos = new ObjectOutputStream(fos)) {
    //         oos.writeObject(this);
    //         oos.flush();
    //     }
    // }

    // public static DomusControl loadStateFile(String filename) throws Exception 
    // {
    //     try (FileInputStream fis = new FileInputStream(filename);
    //          ObjectInputStream ois = new ObjectInputStream(fis)) {
    //         return (DomusControl) ois.readObject();
    //     }
    // }

    public ArrayList<String> getDevicesTypesList() 
    {
        return new ArrayList<>(devicesTypesList);
    }


    // JSON File Serialization
    public void saveStateFileJson(String filename) throws Exception
    {
        // Create parent directories if they don't exist
        File file = new File(filename);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .create();
        String json = gson.toJson(this);
        
        Files.write(Paths.get(filename), json.getBytes(StandardCharsets.UTF_8));
    }

    public static DomusControl loadStateFileJson(String filename) throws Exception
    {
        String json = new String(Files.readAllBytes(Paths.get(filename)), StandardCharsets.UTF_8);
        
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .create();
        return gson.fromJson(json, DomusControl.class);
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

    public boolean login(String email, String password) 
    {
        User user = this.usersMap.get(email);
        if (user != null && user.getPassword().equals(password)) 
        {
            this.currentUserEmail = email;
            setCurrentUser(email);
            return true;
        }
        return false;
    }

    // Users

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

    public String getRoomIDByName(String houseId, String roomName) 
    {
        House house = this.housesMap.get(houseId);
        if (house != null) 
        {
            return house.getRoomIDByName(roomName);
        }
        return null;
    }

    // Devices

   public ArrayList<String> listDevicesInRoom(String houseId, String roomId) 
{
    House house = this.housesMap.get(houseId);

    if (house == null) {
        return new ArrayList<>();
    }

    Room room = house.getRoomInternal(roomId);

    if (room == null) {
        return new ArrayList<>();
    }

    return room.listDevices();
}


    public void createDeviceToRoom(String houseId, String roomId, String deviceName, String deviceType) 
{
    House house = this.housesMap.get(houseId);

    if (house == null) {
        return;
    }

    Device device = createDevice(deviceType, deviceName);

    if (device == null) {
        return;
    }

    Room room = house.getRoomInternal(roomId);

    if (room == null) {
        return;
    }

    room.addDevice(device);
}

    private Room getRoomInternal(String houseId, String roomId) {
    House house = this.housesMap.get(houseId);

    if (house == null) {
        return null;
    }

    return house.getRoomInternal(roomId);
}

public Device getDeviceFromRoom(String houseId, String roomId, String deviceId) {
    Room room = getRoomInternal(houseId, roomId);

    if (room == null) {
        return null;
    }

    return room.getDevice(deviceId);
}

public Device getDeviceInternalFromRoom(String houseId, String roomId, String deviceId) {
    Room room = getRoomInternal(houseId, roomId);

    if (room == null) {
        return null;
    }

    return room.getDeviceInternal(deviceId);
}

public String getDeviceIdByName(String houseId, String roomId, String deviceName) {
    Room room = getRoomInternal(houseId, roomId);

    if (room == null) {
        return null;
    }

    return room.getDeviceIdByName(deviceName);
}

public void turnOnDevice(String houseId, String roomId, String deviceId) {
    Room room = getRoomInternal(houseId, roomId);

    if (room != null) {
        room.turnOnDevice(deviceId);
    }
}

public void turnOffDevice(String houseId, String roomId, String deviceId) {
    Room room = getRoomInternal(houseId, roomId);

    if (room != null) {
        room.turnOffDevice(deviceId);
    }
}

public void toggleDevice(String houseId, String roomId, String deviceId) {
    Room room = getRoomInternal(houseId, roomId);

    if (room != null) {
        room.toggleDevice(deviceId);
    }
}

public void removeDevice(String houseId, String roomId, String deviceId) {
    Room room = getRoomInternal(houseId, roomId);

    if (room != null) {
        room.removeDevice(deviceId);
    }
}

public void setDeviceLevel(String houseId, String roomId, String deviceId, int level) {
    Device device = getDeviceInternalFromRoom(houseId, roomId, deviceId);

    if (device instanceof devices.PercentageDevice percentageDevice) {
        percentageDevice.setLevel(level);
    }
}

    private Device createDevice(String deviceType, String deviceName) 
    {
        if (deviceType == null) 
        {
            return null;
        }

        String normalizedType = deviceType.trim().toLowerCase();
        if (normalizedType.isEmpty()) 
        {
            return null;
        }

        String deviceId = UUID.randomUUID().toString();
        Device device;

        switch (normalizedType) 
        {
            case "blinds":
                device = new Blinds(deviceId, deviceName, "","", 0, 0);
                break;
            case "curtain":
                device = new Curtain(deviceId, deviceName,"", "", 0, 0);
                break;
            case "lamp":
                device = new Lamp(deviceId, deviceName,"", "", 0, 0, 2700);
                break;
            case "garagedoor":
                device = new GarageDoor(deviceId, deviceName,"", "", 0, 0);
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
            case "temperaturesensor":
                device = new TemperatureSensor(deviceId, deviceName,"", "");
                break;
            case "humiditysensor":
                device = new HumiditySensor(deviceId, deviceName,"", "");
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
            case "heater":
                device = new Heater(deviceId, deviceName,"", "", 0);
                break;
            case "airconditioner":
                device = new AirConditioner(deviceId, deviceName,"", "", 0, 20);
                break;
            case "dehumidifier":
                device = new Dehumidifier(deviceId, deviceName,"", "", 0);
                break;
            default:
                return null;
        }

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

// JSON Adapter for LocalDateTime serialization
class LocalDateTimeAdapter implements com.google.gson.JsonSerializer<LocalDateTime>, com.google.gson.JsonDeserializer<LocalDateTime> {
    @Override
    public com.google.gson.JsonElement serialize(LocalDateTime src, java.lang.reflect.Type typeOfSrc, com.google.gson.JsonSerializationContext context) {
        return new com.google.gson.JsonPrimitive(src.toString());
    }

    @Override
    public LocalDateTime deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT, com.google.gson.JsonDeserializationContext context) {
        return LocalDateTime.parse(json.getAsString());
    }
}
package core;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import devices.BinaryDevices.AirConditioner;
import devices.BinaryDevices.Dehumidifier;
import devices.BinaryDevices.Heater;
import devices.BinaryDevices.Relay;
import devices.BinaryDevices.SmartPlug;
import devices.Device;
import devices.PercentageDevice;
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

/**
 * Central controller for DomusControl.
 * Tier 1: entity management + device operations
 * Tier 2: statistics + binary persistence
 * Tier 3: automations, schedules, scenarios
 */
public class DomusControl implements Serializable {

    private transient String currentUserEmail;

    private transient ArrayList<String> devicesTypesList = new ArrayList<>(Arrays.asList(
            "Blinds", "Curtain", "Lamp", "GarageDoor",
            "LightSensor", "MotionSensor", "RainSensor",
            "TemperatureSensor", "HumiditySensor",
            "Relay", "SmartPlug", "Speakers",
            "Heater", "AirConditioner", "Dehumidifier"));

    private transient LocalDateTime simulatedTime;

    private Map<String, User>  usersMap;
    private Map<String, House> housesMap;

    // Tier 3: per-house automations, schedules, scenarios
    private Map<String, List<Automation>> houseAutomations;  // houseId -> list
    private Map<String, List<Schedule>>   houseSchedules;    // houseId -> list
    private Map<String, List<Scenario>>   houseScenarios;    // houseId -> list

    public DomusControl() {
        this.usersMap         = new HashMap<>();
        this.housesMap        = new HashMap<>();
        this.houseAutomations = new HashMap<>();
        this.houseSchedules   = new HashMap<>();
        this.houseScenarios   = new HashMap<>();
        this.simulatedTime    = LocalDateTime.now();
    }

    // =========================================================
    //  JSON Persistence
    // =========================================================

    public void saveStateFileJson(String filename) throws Exception {
        File file = new File(filename);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) parentDir.mkdirs();

        Gson gson = createGson();
        Files.write(Paths.get(filename), gson.toJson(this).getBytes(StandardCharsets.UTF_8));
    }

    public static DomusControl loadStateFileJson(String filename) throws Exception {
        String json = new String(Files.readAllBytes(Paths.get(filename)), StandardCharsets.UTF_8);
        return new DomusControl().createGson().fromJson(json, DomusControl.class);
    }

    // =========================================================
    //  Binary Persistence  (Tier 2)
    // =========================================================

    /**
     * Saves the full application state to a binary file using Java serialization.
     */
    public void saveStateBinary(String filename) throws Exception {
        File file = new File(filename);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) parentDir.mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(this);
        }
    }

    /**
     * Loads application state from a binary file.
     */
    public static DomusControl loadStateBinary(String filename) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            DomusControl dc = (DomusControl) ois.readObject();
            // Re-initialise transient fields
            dc.currentUserEmail  = null;
            dc.devicesTypesList  = new ArrayList<>(Arrays.asList(
                    "Blinds","Curtain","Lamp","GarageDoor",
                    "LightSensor","MotionSensor","RainSensor",
                    "TemperatureSensor","HumiditySensor",
                    "Relay","SmartPlug","Speakers",
                    "Heater","AirConditioner","Dehumidifier"));
            return dc;
        }
    }

    // =========================================================
    //  Gson setup
    // =========================================================

    private Gson createGson() {
        JsonSerializer<Device> deviceSerializer = (src, typeOfSrc, context) -> {
            JsonObject obj = context.serialize(src, src.getClass()).getAsJsonObject();
            obj.addProperty("type", src.getClass().getSimpleName());
            return obj;
        };

        JsonDeserializer<Device> deviceDeserializer = (json, typeOfT, context) -> {
            JsonObject obj = json.getAsJsonObject();
            JsonElement typeElem = obj.get("type");
            if (typeElem == null) throw new JsonParseException("Missing device type field");
            String t = typeElem.getAsString();
            switch (t) {
                case "Blinds":            return context.deserialize(json, Blinds.class);
                case "Curtain":           return context.deserialize(json, Curtain.class);
                case "Lamp":              return context.deserialize(json, Lamp.class);
                case "GarageDoor":        return context.deserialize(json, GarageDoor.class);
                case "LightSensor":       return context.deserialize(json, LightSensor.class);
                case "MotionSensor":      return context.deserialize(json, MotionSensor.class);
                case "RainSensor":        return context.deserialize(json, RainSensor.class);
                case "TemperatureSensor": return context.deserialize(json, TemperatureSensor.class);
                case "HumiditySensor":    return context.deserialize(json, HumiditySensor.class);
                case "Relay":             return context.deserialize(json, Relay.class);
                case "SmartPlug":         return context.deserialize(json, SmartPlug.class);
                case "Speakers":          return context.deserialize(json, Speakers.class);
                case "Heater":            return context.deserialize(json, Heater.class);
                case "AirConditioner":    return context.deserialize(json, AirConditioner.class);
                case "Dehumidifier":      return context.deserialize(json, Dehumidifier.class);
                default: throw new JsonParseException("Unknown device type: " + t);
            }
        };

        return new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .registerTypeAdapter(LocalTime.class,     new LocalTimeAdapter())
                .registerTypeAdapter(Device.class, deviceSerializer)
                .registerTypeAdapter(Device.class, deviceDeserializer)
                .create();
    }

    // =========================================================
    //  Current user
    // =========================================================

    public String getCurrentUser()       { return currentUserEmail; }
    public void   setCurrentUser(String email) { this.currentUserEmail = email; }

    public boolean login(String email, String password) {
        User user = usersMap.get(email);
        if (user != null && user.getPassword().equals(password)) {
            currentUserEmail = email;
            return true;
        }
        return false;
    }

    // =========================================================
    //  Users
    // =========================================================

    public void createUser(String email, String password) {
        usersMap.put(email, new User(email, password));
    }

    public boolean hasUser(String email) { return usersMap.containsKey(email); }

    public User getUser(String email) {
        User u = usersMap.get(email);
        return (u == null) ? null : u.clone();
    }

    public ArrayList<String> listHousesAddressOfUser(String email) {
        User user = usersMap.get(email);
        ArrayList<String> addresses = new ArrayList<>();
        if (user != null) {
            for (String houseId : user.listHouses()) {
                House h = housesMap.get(houseId);
                if (h != null) addresses.add(h.getAddress());
            }
        }
        return addresses;
    }

    // =========================================================
    //  Houses
    // =========================================================

    public void createHouse(String address, String adminID) {
        String id = UUID.randomUUID().toString();
        House house = new House(id, address, adminID);
        housesMap.put(id, house);
        associateHouseToUser(adminID, id);
    }

    public boolean hasHouse(String id)    { return housesMap.containsKey(id); }

    public House getHouse(String id) {
        House h = housesMap.get(id);
        return (h == null) ? null : h.clone();
    }

    public String getHouseAddress(String houseId) {
        House h = housesMap.get(houseId);
        return (h == null) ? null : h.getAddress();
    }

    public String getHouseAdminId(String houseId) {
        House h = housesMap.get(houseId);
        return (h == null) ? null : h.getAdminId();
    }

    public String getHouseNumberOfRooms(String houseId) {
        House h = housesMap.get(houseId);
        return (h == null) ? null : String.valueOf(h.getNumberOfRooms());
    }

    public boolean associateHouseToUser(String userEmail, String houseId) {
        User user = this.usersMap.get(userEmail);
        House house = this.housesMap.get(houseId);

        if (user != null && house != null) {
            user.addHouse(house);
            return true;
        }
        return false;
    }

    public String getHouseByIndex(int index, String userEmail) {
        User user = usersMap.get(userEmail);
        return (user == null) ? null : user.getHouseByIndex(index);
    }

    /** Returns all house IDs in the system (for global statistics). */
    public List<String> getAllHouseIds() {
        return new ArrayList<>(housesMap.keySet());
    }

    // =========================================================
    //  Rooms
    // =========================================================

    public void createRoomInHouse(String houseId, String roomName) {
        House house = housesMap.get(houseId);
        if (house != null) {
            String roomID = houseId + "_" + UUID.randomUUID();
            house.addRoom(new Room(roomID, roomName));
        }
    }

    public ArrayList<String> listRoomsInHouse(String houseId) {
        House house = housesMap.get(houseId);
        return (house != null) ? house.listRoomsNames() : new ArrayList<>();
    }

    public ArrayList<String> listRoomIDsInHouse(String houseId) {
        House house = housesMap.get(houseId);
        if (house == null) return new ArrayList<>();
        
        ArrayList<String> ids = new ArrayList<>();
        for (String roomName : house.listRoomsNames()) {
            String roomId = getRoomIDByName(houseId, roomName);
            if (roomId != null) {
                ids.add(roomId);
            }
        }
        return ids;
    }

    public Room getRoomFromHouse(String houseId, String roomId) {
        House house = housesMap.get(houseId);
        return (house == null) ? null : house.getRoom(roomId);
    }

    public String getRoomIDByName(String houseId, String roomName) {
        House house = housesMap.get(houseId);
        return (house != null) ? house.getRoomIDByName(roomName) : null;
    }

    private Room getRoomInternal(String houseId, String roomId) {
        House house = housesMap.get(houseId);
        return (house == null) ? null : house.getRoomInternal(roomId);
    }

    // =========================================================
    //  Devices
    // =========================================================

    public ArrayList<String> getDevicesTypesList() { return new ArrayList<>(devicesTypesList); }

    public ArrayList<String> listDevicesInRoom(String houseId, String roomId) {
        Room room = getRoomInternal(houseId, roomId);
        return (room != null) ? room.listDevices() : new ArrayList<>();
    }

    public void createDeviceToRoom(String houseId, String roomId, String deviceName, String deviceType) {
        Room room = getRoomInternal(houseId, roomId);
        if (room == null) return;
        Device device = createDevice(deviceType, deviceName);
        if (device != null) room.addDevice(device);
    }

    public Device getDeviceFromRoom(String houseId, String roomId, String deviceId) {
        Room room = getRoomInternal(houseId, roomId);
        return (room == null) ? null : room.getDevice(deviceId);
    }

    public Device getDeviceInternalFromRoom(String houseId, String roomId, String deviceId) {
        Room room = getRoomInternal(houseId, roomId);
        return (room == null) ? null : room.getDeviceInternal(deviceId);
    }

    public String getDeviceIdByName(String houseId, String roomId, String deviceName) {
        Room room = getRoomInternal(houseId, roomId);
        return (room == null) ? null : room.getDeviceIdByName(deviceName);
    }

    public void turnOnDevice(String houseId, String roomId, String deviceId) {
        Room room = getRoomInternal(houseId, roomId);
        if (room != null) room.turnOnDevice(deviceId);
    }

    public void turnOffDevice(String houseId, String roomId, String deviceId) {
        Room room = getRoomInternal(houseId, roomId);
        if (room != null) room.turnOffDevice(deviceId);
    }

    public void toggleDevice(String houseId, String roomId, String deviceId) {
        Room room = getRoomInternal(houseId, roomId);
        if (room != null) room.toggleDevice(deviceId);
    }

    public void removeDevice(String houseId, String roomId, String deviceId) {
        Room room = getRoomInternal(houseId, roomId);
        if (room != null) room.removeDevice(deviceId);
    }

    public void setDeviceLevel(String houseId, String roomId, String deviceId, int level) {
        Device device = getDeviceInternalFromRoom(houseId, roomId, deviceId);
        if (device instanceof PercentageDevice pd) pd.setLevel(level);
    }

    // =========================================================
    //  TIER 2 — Statistics
    // =========================================================

    /**
     * Total wattage of all currently-ON devices in a house.
     */
    public int getCurrentHouseConsumption(String houseId) {
        House house = housesMap.get(houseId);
        return (house == null) ? 0 : house.getTotalConsumption();
    }

    /**
     * Returns the address of the house with the highest current consumption.
     * Returns null if no houses exist.
     */
    public String getHouseWithHighestConsumption() {
        String bestId      = null;
        int    bestWattage = -1;
        for (Map.Entry<String, House> entry : housesMap.entrySet()) {
            int consumption = entry.getValue().getTotalConsumption();
            if (consumption > bestWattage) {
                bestWattage = consumption;
                bestId      = entry.getKey();
            }
        }
        return (bestId == null) ? null : housesMap.get(bestId).getAddress();
    }

    /**
     * Top N devices in a house sorted by activation count (descending).
     * Returns list of "DeviceName (Room) - X activações, Y min"
     */
    public List<String> getTopDevicesByActivations(String houseId, int limit) {
        House house = housesMap.get(houseId);
        if (house == null) return Collections.emptyList();

        List<DeviceInfo> all = collectAllDeviceInfos(house);
        all.sort(Comparator.comparingInt(DeviceInfo::activations).reversed());

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, all.size()); i++) {
            DeviceInfo di = all.get(i);
            result.add(String.format("%s (%s) - %d activações, %d min ligado",
                    di.deviceName(), di.roomName(), di.activations(), di.onTimeMinutes()));
        }
        return result;
    }

    /**
     * Top N devices in a house sorted by total on-time (descending).
     */
    public List<String> getTopDevicesByOnTime(String houseId, int limit) {
        House house = housesMap.get(houseId);
        if (house == null) return Collections.emptyList();

        List<DeviceInfo> all = collectAllDeviceInfos(house);
        all.sort(Comparator.comparingLong(DeviceInfo::onTimeMinutes).reversed());

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, all.size()); i++) {
            DeviceInfo di = all.get(i);
            result.add(String.format("%s (%s) - %d min ligado, %d activações",
                    di.deviceName(), di.roomName(), di.onTimeMinutes(), di.activations()));
        }
        return result;
    }

    /**
     * Top N rooms (globally, across all houses) by device count.
     * Returns "RoomName @ HouseAddress - X dispositivos"
     */
    public List<String> getTopRoomsByDeviceCount(int limit) {
        record RoomEntry(String roomName, String houseAddress, int count) {}
        List<RoomEntry> entries = new ArrayList<>();

        for (House house : housesMap.values()) {
            for (String roomName : house.listRoomsNames()) {
                String roomId = house.getRoomIDByName(roomName);
                Room   room   = house.getRoomInternal(roomId);
                if (room != null) {
                    entries.add(new RoomEntry(roomName, house.getAddress(), room.getNumberOfDevices()));
                }
            }
        }

        entries.sort(Comparator.comparingInt(RoomEntry::count).reversed());

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, entries.size()); i++) {
            RoomEntry re = entries.get(i);
            result.add(String.format("%s @ %s - %d dispositivos", re.roomName(), re.houseAddress(), re.count()));
        }
        return result;
    }

    /**
     * Total devices across all houses owned by a user.
     */
    public int getTotalDevicesForUser(String userEmail) {
        User user = usersMap.get(userEmail);
        if (user == null) return 0;
        int total = 0;
        for (String houseId : user.listHouses()) {
            House h = housesMap.get(houseId);
            if (h != null) total += h.getNumberOfDevices();
        }
        return total;
    }

    /**
     * Number of ON devices in a house right now.
     */
    public int getActiveDeviceCount(String houseId) {
        House house = housesMap.get(houseId);
        if (house == null) return 0;
        int count = 0;
        for (String roomName : house.listRoomsNames()) {
            String roomId = house.getRoomIDByName(roomName);
            Room room = house.getRoomInternal(roomId);
            if (room != null) {
                for (Device d : room.getDevices()) {
                    if (d.getState()) count++;
                }
            }
        }
        return count;
    }

    // Helper record + collector
    private record DeviceInfo(String deviceName, String roomName, int activations, long onTimeMinutes) {}

    private List<DeviceInfo> collectAllDeviceInfos(House house) {
        List<DeviceInfo> list = new ArrayList<>();
        for (String roomName : house.listRoomsNames()) {
            String roomId = house.getRoomIDByName(roomName);
            Room room = house.getRoomInternal(roomId);
            if (room != null) {
                for (Device d : room.getDevices()) {
                    list.add(new DeviceInfo(d.getName(), roomName, d.getActivationCount(), d.getTotalOnTimeMinutes()));
                }
            }
        }
        return list;
    }

    // =========================================================
    //  TIER 3 — Automations
    // =========================================================

    public void addAutomationToHouse(String houseId, Automation automation) {
        houseAutomations.computeIfAbsent(houseId, k -> new ArrayList<>()).add(automation);
    }

    public void removeAutomationFromHouse(String houseId, String name) {
        List<Automation> list = houseAutomations.get(houseId);
        if (list != null) list.removeIf(a -> a.getName().equals(name));
    }

    public List<String> listAutomationNamesForHouse(String houseId) {
        List<Automation> list = houseAutomations.getOrDefault(houseId, Collections.emptyList());
        List<String> names = new ArrayList<>();
        for (Automation a : list) names.add(a.getName());
        return names;
    }

    /**
     * Evaluates all automations for the house and executes those whose conditions are met.
     * @return names of automations that fired.
     */
    public List<String> evaluateAutomationsForHouse(String houseId) {
        List<Automation> list = houseAutomations.getOrDefault(houseId, Collections.emptyList());
        List<String> fired = new ArrayList<>();
        for (Automation a : list) {
            if (a.checkAndExecute()) fired.add(a.getName());
        }
        return fired;
    }

    // =========================================================
    //  TIER 3 — Schedules
    // =========================================================

    public void addScheduleToHouse(String houseId, Schedule schedule) {
        houseSchedules.computeIfAbsent(houseId, k -> new ArrayList<>()).add(schedule);
    }

    public void removeScheduleFromHouse(String houseId, String name) {
        List<Schedule> list = houseSchedules.get(houseId);
        if (list != null) list.removeIf(s -> s.getName().equals(name));
    }

    public List<String> listScheduleNamesForHouse(String houseId) {
        List<Schedule> list = houseSchedules.getOrDefault(houseId, Collections.emptyList());
        List<String> names = new ArrayList<>();
        for (Schedule s : list) names.add(s.getName() + " @ " + s.getTime());
        return names;
    }

    /**
     * Evaluates all schedules for a house given the current simulated time.
     * @return names of schedules that fired.
     */
    public List<String> evaluateSchedulesForHouse(String houseId) {
        LocalTime now = simulatedTime.toLocalTime();
        List<Schedule> list = houseSchedules.getOrDefault(houseId, Collections.emptyList());
        List<String> fired = new ArrayList<>();
        for (Schedule s : list) {
            if (s.shouldRun(now)) {
                s.execute();
                fired.add(s.getName());
            }
        }
        return fired;
    }

    // =========================================================
    //  TIER 3 — Scenarios
    // =========================================================

    public void addScenarioToHouse(String houseId, Scenario scenario) {
        houseScenarios.computeIfAbsent(houseId, k -> new ArrayList<>()).add(scenario);
    }

    public void removeScenarioFromHouse(String houseId, String name) {
        List<Scenario> list = houseScenarios.get(houseId);
        if (list != null) list.removeIf(s -> s.getName().equals(name));
    }

    public List<String> listScenarioNamesForHouse(String houseId) {
        List<Scenario> list = houseScenarios.getOrDefault(houseId, Collections.emptyList());
        List<String> names = new ArrayList<>();
        for (Scenario s : list) names.add(s.getName());
        return names;
    }

    /**
     * Executes a scenario by name for a house.
     * @return true if the scenario was found and executed.
     */
    public boolean executeScenario(String houseId, String scenarioName) {
        List<Scenario> list = houseScenarios.getOrDefault(houseId, Collections.emptyList());
        for (Scenario s : list) {
            if (s.getName().equalsIgnoreCase(scenarioName)) {
                s.execute();
                return true;
            }
        }
        return false;
    }

    // =========================================================
    //  TIER 3 — Simulated time + tick
    // =========================================================

    public LocalDateTime getSimulatedTime() { return simulatedTime; }

    /**
     * Advances simulated time and auto-triggers schedules and automations for ALL houses.
     */
    public void advanceTime(int minutes) {
        simulatedTime = simulatedTime.plusMinutes(minutes);
        System.out.println("[Tempo simulado: " + simulatedTime + "]");
        for (String houseId : housesMap.keySet()) {
            // Schedules
            List<String> firedS = evaluateSchedulesForHouse(houseId);
            for (String name : firedS)
                System.out.println("  ⏰ Escalonamento disparou: " + name + " (casa " + getHouseAddress(houseId) + ")");
            // Automations
            List<String> firedA = evaluateAutomationsForHouse(houseId);
            for (String name : firedA)
                System.out.println("  🤖 Automação disparou: " + name + " (casa " + getHouseAddress(houseId) + ")");
        }
    }

    // =========================================================
    //  Device factory
    // =========================================================

    private Device createDevice(String deviceType, String deviceName) {
        if (deviceType == null || deviceType.isBlank()) return null;
        String id = UUID.randomUUID().toString();
        switch (deviceType.trim().toLowerCase()) {
            case "blinds":            return new Blinds(id, deviceName, "", "", 0, 0);
            case "curtain":           return new Curtain(id, deviceName, "", "", 0, 0);
            case "lamp":              return new Lamp(id, deviceName, "", "", 0, 0, 2700);
            case "garagedoor":        return new GarageDoor(id, deviceName, "", "", 0, 0);
            case "lightsensor":       return new LightSensor(id, deviceName, "", "");
            case "motionsensor":      return new MotionSensor(id, deviceName, "", "");
            case "rainsensor":        return new RainSensor(id, deviceName, "", "");
            case "temperaturesensor": return new TemperatureSensor(id, deviceName, "", "");
            case "humiditysensor":    return new HumiditySensor(id, deviceName, "", "");
            case "relay":             return new Relay(id, deviceName, "", "", 0);
            case "smartplug":         return new SmartPlug(id, deviceName, "", "", 0);
            case "speakers":          return new Speakers(id, deviceName, "", "", 0, 0);
            case "heater":            return new Heater(id, deviceName, "", "", 0);
            case "airconditioner":    return new AirConditioner(id, deviceName, "", "", 0, 20);
            case "dehumidifier":      return new Dehumidifier(id, deviceName, "", "", 0);
            default:                  return null;
        }
    }
}

// ---------------------------------------------------------------------------
//  Gson adapters
// ---------------------------------------------------------------------------

class LocalDateTimeAdapter
        implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {
    @Override
    public JsonElement serialize(LocalDateTime src, java.lang.reflect.Type t, JsonSerializationContext ctx) {
        return new JsonPrimitive(src.toString());
    }
    @Override
    public LocalDateTime deserialize(JsonElement json, java.lang.reflect.Type t, JsonDeserializationContext ctx) {
        return LocalDateTime.parse(json.getAsString());
    }
}

class LocalTimeAdapter
        implements JsonSerializer<LocalTime>, JsonDeserializer<LocalTime> {
    @Override
    public JsonElement serialize(LocalTime src, java.lang.reflect.Type t, JsonSerializationContext ctx) {
        return new JsonPrimitive(src.toString());
    }
    @Override
    public LocalTime deserialize(JsonElement json, java.lang.reflect.Type t, JsonDeserializationContext ctx) {
        return LocalTime.parse(json.getAsString());
    }
}
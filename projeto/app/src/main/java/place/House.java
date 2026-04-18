package place;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import devices.Device;

public class House implements Serializable {
    private String id;
    private String address;
    private Map<String, Room> rooms;

    public House(String id, String address) {
        this.id = id;
        this.address = address;
        this.rooms = new HashMap<>();
    }

    public House(House other) {
        this.id = other.id;
        this.address = other.address;
        this.rooms = new HashMap<>();

        for (Room r : other.rooms.values()) {
            this.rooms.put(r.getId(), r.clone());
        }
    }

    public String getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean hasRoom(String roomId) {
        return this.rooms.containsKey(roomId);
    }

    public void addRoom(Room room) {
        if (room != null) {
            this.rooms.put(room.getId(), room.clone());
        }
    }

    public Room getRoom(String roomId) {
        Room r = this.rooms.get(roomId);
        return (r == null) ? null : r.clone();
    }

    public Room getRoomInternal(String roomId) {
        return this.rooms.get(roomId);
    }

    public void removeRoom(String roomId) {
        this.rooms.remove(roomId);
    }

    public int getNumberOfRooms() {
        return this.rooms.size();
    }

    public List<Room> getRooms() {
        List<Room> copy = new ArrayList<>();

        for (Room r : this.rooms.values()) {
            copy.add(r.clone());
        }

        return copy;
    }

    public void addDeviceToRoom(String roomId, Device device) {
        Room room = this.rooms.get(roomId);
        if (room != null && device != null) {
            room.addDevice(device);
        }
    }

    public Device getDeviceFromRoom(String roomId, String deviceId) {
        Room room = this.rooms.get(roomId);
        if (room == null) {
            return null;
        }

        return room.getDevice(deviceId);
    }

    public void removeDeviceFromRoom(String roomId, String deviceId) {
        Room room = this.rooms.get(roomId);
        if (room != null) {
            room.removeDevice(deviceId);
        }
    }

    public void turnOnDeviceInRoom(String roomId, String deviceId) {
        Room room = this.rooms.get(roomId);
        if (room != null) {
            room.turnOnDevice(deviceId);
        }
    }

    public void turnOffDeviceInRoom(String roomId, String deviceId) {
        Room room = this.rooms.get(roomId);
        if (room != null) {
            room.turnOffDevice(deviceId);
        }
    }

    public void toggleDeviceInRoom(String roomId, String deviceId) {
        Room room = this.rooms.get(roomId);
        if (room != null) {
            room.toggleDevice(deviceId);
        }
    }

    public int getNumberOfDevices() {
        int total = 0;

        for (Room r : this.rooms.values()) {
            total += r.getNumberOfDevices();
        }

        return total;
    }

    public House clone() {
        return new House(this);
    }

    @Override
    public String toString() {
        return "House{" +
                "id='" + id + '\'' +
                ", address='" + address + '\'' +
                ", numberOfRooms=" + rooms.size() +
                ", numberOfDevices=" + getNumberOfDevices() +
                '}';
    }
}
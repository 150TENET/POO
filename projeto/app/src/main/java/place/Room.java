package place;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import devices.Device;

public class Room implements Serializable {
    private String id;
    private String name;
    private Map<String, Device> devices;

    public Room(String id, String name) {
        this.id = id;
        this.name = name;
        this.devices = new HashMap<>();
    }

    public Room(Room other) {
        this.id = other.id;
        this.name = other.name;
        this.devices = new HashMap<>();

        for (Device d : other.devices.values()) {
            this.devices.put(d.getId(), d.clone());
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean hasDevice(String deviceId) {
        return this.devices.containsKey(deviceId);
    }

    public void addDevice(Device device) {
        if (device != null) {
            this.devices.put(device.getId(), device.clone());
        }
    }

    public Device getDevice(String deviceId) {
        Device d = this.devices.get(deviceId);
        return (d == null) ? null : d.clone();
    }

    public Device getDeviceInternal(String deviceId) {
        return this.devices.get(deviceId);
    }

    public String getDeviceIdByName(String deviceName) {
        for (Device d : this.devices.values()) {
            if (d.getName().equals(deviceName)) {
                return d.getId();
            }
        }
        return null;
    }

    public void removeDevice(String deviceId) {
        this.devices.remove(deviceId);
    }

    public int getNumberOfDevices() {
        return this.devices.size();
    }

    public List<Device> getDevices() {
        List<Device> copy = new ArrayList<>();

        for (Device d : this.devices.values()) {
            copy.add(d.clone());
        }

        return copy;
    }

    public void turnOnDevice(String deviceId) {
        Device d = this.devices.get(deviceId);
        if (d != null) {
            d.turnOn();
        }
    }

    public void turnOffDevice(String deviceId) {
        Device d = this.devices.get(deviceId);
        if (d != null) {
            d.turnOff();
        }
    }

    public void toggleDevice(String deviceId) {
        Device d = this.devices.get(deviceId);
        if (d != null) {
            d.switchState();
        }
    }

    public ArrayList<String> listDevices() {
        ArrayList<String> deviceList = new ArrayList<>();

        for (Device d : this.devices.values()) {
            deviceList.add(d.getName());
        }

        return deviceList;
    }

    public int getTotalConsumption() {
        int total = 0;
        for (Device d : this.devices.values()) 
        {
            total += d.getWattage();
        }
        return total;
    }

    @Override
    public Room clone() {
        return new Room(this);
    }
}
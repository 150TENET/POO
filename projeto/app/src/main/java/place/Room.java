package place;

import devices.*;

import java.util.Map;
import java.util.HashMap;

public class Room 
{
    private String id;
    private String name;
    private Map<String, Device> devices;

    public Room(String id, String name) 
    {
        this.id = id;
        this.name = name;
        this.devices = new HashMap<>();
    }

    // Setters e Getters
    public void setId(String id)                { this.id = id; }
    public void setName(String name)            { this.name = name; }

    public String getId()                       { return id; }
    public String getName()                     { return name; }

    public void addDeviceToRoom(Device device)  { devices.put(device.getId(), device); }
    public void removeDeviceFromRoom(String id) { devices.remove(id); }
    public Device getDevice(String id)          { return devices.get(id); }
 
}
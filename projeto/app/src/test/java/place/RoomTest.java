package place;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import devices.BinaryDevices.Heater;
import devices.PercentageDevices.Lamp;

import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {
    
    private Room room;
    private Heater heater;
    private Lamp lamp;
    
    @BeforeEach
    public void setUp() {
        room = new Room("R001", "Living Room");
        heater = new Heater("D001", "Aquecedor", "Delonghi", "H100", 2000.0);
        lamp = new Lamp("D002", "Luminária", "Philips", "LED100", 15.0, 100, 3000);
    }
    
    @Test
    public void testRoomCreation() {
        assertEquals("R001", room.getId());
        assertEquals("Living Room", room.getName());
        assertEquals(0, room.getNumberOfDevices());
    }
    
    @Test
    public void testSetName() {
        room.setName("Bedroom");
        assertEquals("Bedroom", room.getName());
    }
    
    @Test
    public void testAddDevice() {
        room.addDevice(heater);
        assertEquals(1, room.getNumberOfDevices());
        assertTrue(room.hasDevice("D001"));
    }
    
    @Test
    public void testAddMultipleDevices() {
        room.addDevice(heater);
        room.addDevice(lamp);
        assertEquals(2, room.getNumberOfDevices());
    }
    
    @Test
    public void testAddNullDevice() {
        room.addDevice(null);
        assertEquals(0, room.getNumberOfDevices());
    }
    
    @Test
    public void testHasDevice() {
        room.addDevice(heater);
        assertTrue(room.hasDevice("D001"));
        assertFalse(room.hasDevice("D002"));
    }
    
    @Test
    public void testGetDevice() {
        room.addDevice(heater);
        
        Heater retrieved = (Heater) room.getDevice("D001");
        assertNotNull(retrieved);
        assertEquals("D001", retrieved.getId());
        assertEquals("Aquecedor", retrieved.getName());
    }
    
    @Test
    public void testGetDevice_Null() {
        Heater notFound = (Heater) room.getDevice("D999");
        assertNull(notFound);
    }
    
    @Test
    public void testGetDeviceIdByName() {
        room.addDevice(heater);
        room.addDevice(lamp);
        
        assertEquals("D001", room.getDeviceIdByName("Aquecedor"));
        assertEquals("D002", room.getDeviceIdByName("Luminária"));
        assertNull(room.getDeviceIdByName("NonExistent"));
    }
    
    @Test
    public void testRemoveDevice() {
        room.addDevice(heater);
        room.addDevice(lamp);
        assertEquals(2, room.getNumberOfDevices());
        
        room.removeDevice("D001");
        assertEquals(1, room.getNumberOfDevices());
        assertFalse(room.hasDevice("D001"));
    }
    
    @Test
    public void testGetDevices() {
        room.addDevice(heater);
        room.addDevice(lamp);
        
        var devices = room.getDevices();
        assertEquals(2, devices.size());
    }
    
    @Test
    public void testTurnOnDevice() {
        room.addDevice(heater);
        assertFalse(heater.getState());
        
        room.turnOnDevice("D001");
        assertTrue(room.getDevice("D001").getState());
    }
    
    @Test
    public void testTurnOffDevice() {
        room.addDevice(heater);
        heater.turnOn();
        
        room.turnOffDevice("D001");
        assertFalse(room.getDevice("D001").getState());
    }
    
    @Test
    public void testGetNumberOfDevices() {
        assertEquals(0, room.getNumberOfDevices());
        room.addDevice(heater);
        assertEquals(1, room.getNumberOfDevices());
        room.addDevice(lamp);
        assertEquals(2, room.getNumberOfDevices());
    }
    
    @Test
    public void testClone() {
        room.addDevice(heater);
        room.addDevice(lamp);
        
        Room cloned = room.clone();
        
        assertEquals(room.getId(), cloned.getId());
        assertEquals(room.getName(), cloned.getName());
        assertEquals(room.getNumberOfDevices(), cloned.getNumberOfDevices());
        
        // Verify independence
        cloned.removeDevice("D001");
        assertEquals(2, room.getNumberOfDevices());
        assertEquals(1, cloned.getNumberOfDevices());
    }
}

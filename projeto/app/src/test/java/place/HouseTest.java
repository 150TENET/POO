package place;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import devices.BinaryDevices.Heater;
import devices.PercentageDevices.Lamp;

import static org.junit.jupiter.api.Assertions.*;

public class HouseTest {
    
    private House house;
    private Room livingRoom;
    private Room bedroom;
    
    @BeforeEach
    public void setUp() {
        house = new House("H001", "Rua das Flores 123", "admin@email.com");
        livingRoom = new Room("R001", "Living Room");
        bedroom = new Room("R002", "Bedroom");
    }
    
    @Test
    public void testHouseCreation() {
        assertEquals("H001", house.getId());
        assertEquals("Rua das Flores 123", house.getAddress());
        assertEquals("admin@email.com", house.getAdminId());
        assertEquals(0, house.getNumberOfRooms());
    }
    
    @Test
    public void testSetId() {
        house.setId("H002");
        assertEquals("H002", house.getId());
    }
    
    @Test
    public void testSetAddress() {
        house.setAddress("Avenida Nova 456");
        assertEquals("Avenida Nova 456", house.getAddress());
    }
    
    @Test
    public void testSetAdminId() {
        house.setAdminId("newadmin@email.com");
        assertEquals("newadmin@email.com", house.getAdminId());
    }
    
    @Test
    public void testAddRoom() {
        house.addRoom(livingRoom);
        assertEquals(1, house.getNumberOfRooms());
        assertTrue(house.hasRoom("R001"));
    }
    
    @Test
    public void testAddMultipleRooms() {
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        assertEquals(2, house.getNumberOfRooms());
    }
    
    @Test
    public void testAddNullRoom() {
        house.addRoom(null);
        assertEquals(0, house.getNumberOfRooms());
    }
    
    @Test
    public void testHasRoom() {
        house.addRoom(livingRoom);
        assertTrue(house.hasRoom("R001"));
        assertFalse(house.hasRoom("R999"));
    }
    
    @Test
    public void testGetRoom() {
        house.addRoom(livingRoom);
        Room retrieved = house.getRoom("R001");
        
        assertNotNull(retrieved);
        assertEquals("R001", retrieved.getId());
        assertEquals("Living Room", retrieved.getName());
    }
    
    @Test
    public void testGetRoom_Null() {
        Room notFound = house.getRoom("R999");
        assertNull(notFound);
    }
    
    @Test
    public void testGetRoomIdByName() {
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        
        assertEquals("R001", house.getRoomIDByName("Living Room"));
        assertEquals("R002", house.getRoomIDByName("Bedroom"));
        assertNull(house.getRoomIDByName("NonExistent"));
    }
    
    @Test
    public void testRemoveRoom() {
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        assertEquals(2, house.getNumberOfRooms());
        
        house.removeRoom("R001");
        assertEquals(1, house.getNumberOfRooms());
        assertFalse(house.hasRoom("R001"));
    }
    
    @Test
    public void testListRoomsNames() {
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        
        var roomNames = house.listRoomsNames();
        assertEquals(2, roomNames.size());
        assertTrue(roomNames.contains("Living Room"));
        assertTrue(roomNames.contains("Bedroom"));
    }
    
    @Test
    public void testGetNumberOfRooms() {
        assertEquals(0, house.getNumberOfRooms());
        house.addRoom(livingRoom);
        assertEquals(1, house.getNumberOfRooms());
        house.addRoom(bedroom);
        assertEquals(2, house.getNumberOfRooms());
    }
    
    @Test
    public void testGetNumberOfDevices() {
        Heater heater = new Heater("D001", "Aquecedor", "Delonghi", "H100", 2000.0);
        Lamp lamp = new Lamp("D002", "Luminária", "Philips", "LED100", 15.0, 100, 3000);
        
        livingRoom.addDevice(heater);
        bedroom.addDevice(lamp);
        
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        
        assertEquals(2, house.getNumberOfDevices());
    }
    
    @Test
    public void testGetTotalConsumption() {
        Heater heater = new Heater("D001", "Aquecedor", "Delonghi", "H100", 2000.0);
        Lamp lamp = new Lamp("D002", "Luminária", "Philips", "LED100", 15.0, 100, 3000);
        
        heater.turnOn();
        lamp.turnOn();
        
        livingRoom.addDevice(heater);
        bedroom.addDevice(lamp);
        
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        
        int totalConsumption = house.getTotalConsumption();
        assertEquals(2000 + 15, totalConsumption);
    }
    
    @Test
    public void testClone() {
        house.addRoom(livingRoom);
        house.addRoom(bedroom);
        
        House cloned = house.clone();
        
        assertEquals(house.getId(), cloned.getId());
        assertEquals(house.getAddress(), cloned.getAddress());
        assertEquals(house.getNumberOfRooms(), cloned.getNumberOfRooms());
        
        // Verify independence
        cloned.removeRoom("R001");
        assertEquals(2, house.getNumberOfRooms());
        assertEquals(1, cloned.getNumberOfRooms());
    }
}

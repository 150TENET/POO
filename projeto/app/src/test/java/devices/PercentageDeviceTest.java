package devices;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import devices.PercentageDevices.Lamp;

import static org.junit.jupiter.api.Assertions.*;

public class PercentageDeviceTest {
    
    private Lamp lamp;
    
    @BeforeEach
    public void setUp() {
        lamp = new Lamp("L001", "Luminária Sala", "Philips", "LED100", 15.0, 100, 3000);
    }
    
    @Test
    public void testPercentageDeviceCreation() {
        assertEquals("L001", lamp.getId());
        assertEquals("Luminária Sala", lamp.getName());
        assertEquals(15, lamp.getWattage());
        assertEquals(100, lamp.getLevel());
        assertTrue(lamp.getState());
    }
    
    @Test
    public void testSetLevel_Valid() {
        lamp.setLevel(50);
        assertEquals(50, lamp.getLevel());
        assertTrue(lamp.getState());
    }
    
    @Test
    public void testSetLevel_ToZero() {
        lamp.setLevel(50);
        assertTrue(lamp.getState());
        
        lamp.setLevel(0);
        assertEquals(0, lamp.getLevel());
        assertFalse(lamp.getState());
    }
    
    @Test
    public void testSetLevel_ToMax() {
        lamp.setLevel(50);
        lamp.setLevel(100);
        assertEquals(100, lamp.getLevel());
        assertTrue(lamp.getState());
    }
    
    @Test
    public void testSetLevel_Invalid_Negative() {
        assertThrows(IllegalArgumentException.class, () -> {
            lamp.setLevel(-1);
        });
    }
    
    @Test
    public void testSetLevel_Invalid_OverMax() {
        assertThrows(IllegalArgumentException.class, () -> {
            lamp.setLevel(101);
        });
    }
    
    @Test
    public void testSetLevel_Range() {
        for (int level = 1; level <= 100; level += 10) {
            lamp.setLevel(level);
            assertEquals(level, lamp.getLevel());
            assertTrue(lamp.getState());
        }
    }
    
    @Test
    public void testClone() {
        lamp.setLevel(75);
        
        Lamp cloned = lamp.clone();
        
        assertEquals(lamp.getId(), cloned.getId());
        assertEquals(lamp.getName(), cloned.getName());
        assertEquals(lamp.getLevel(), cloned.getLevel());
        assertEquals(lamp.getState(), cloned.getState());
    }
    
    @Test
    public void testInitialActivation() {
        // When created with level > 0, device should be turned on
        Lamp newLamp = new Lamp("L002", "Nova Luminária", "Philips", "LED200", 20.0, 50, 3000);
        assertEquals(1, newLamp.getActivationCount());
        assertTrue(newLamp.getState());
    }
    
    @Test
    public void testActivationCount_AfterLevelChanges() {
        lamp.setLevel(0); // off = 1 activation when turned off implicitly
        assertEquals(1, lamp.getActivationCount()); // turned on at creation + turned on at 50
    }
}

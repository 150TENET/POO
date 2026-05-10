package devices;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import devices.BinaryDevices.Heater;

import static org.junit.jupiter.api.Assertions.*;

public class BinaryDeviceTest {
    
    private Heater heater;
    
    @BeforeEach
    public void setUp() {
        heater = new Heater("D001", "Aquecedor Sala", "Delonghi", "H100", 2000.0);
    }
    
    @Test
    public void testDeviceCreation() {
        assertEquals("D001", heater.getId());
        assertEquals("Aquecedor Sala", heater.getName());
        assertEquals("Delonghi", heater.getBrand());
        assertEquals("H100", heater.getModel());
        assertEquals(2000, heater.getWattage());
        assertFalse(heater.getState());
    }
    
    @Test
    public void testTurnOn() {
        heater.turnOn();
        assertTrue(heater.getState());
        assertEquals(1, heater.getActivationCount());
    }
    
    @Test
    public void testTurnOff() {
        heater.turnOn();
        assertTrue(heater.getState());
        
        heater.turnOff();
        assertFalse(heater.getState());
    }
    
    @Test
    public void testTurnOnTwice() {
        heater.turnOn();
        heater.turnOn(); // shouldn't increment again
        assertEquals(1, heater.getActivationCount());
    }
    
    @Test
    public void testTurnOffWhenAlreadyOff() {
        heater.turnOff(); // should not cause issues
        assertFalse(heater.getState());
        assertEquals(0, heater.getActivationCount());
    }
    
    @Test
    public void testSwitchState() {
        assertFalse(heater.getState());
        heater.switchState();
        assertTrue(heater.getState());
        heater.switchState();
        assertFalse(heater.getState());
    }
    
    @Test
    public void testActivationCount() {
        heater.turnOn();
        heater.turnOff();
        heater.turnOn();
        heater.turnOff();
        heater.turnOn();
        heater.turnOff();
        
        assertEquals(3, heater.getActivationCount());
    }
    
    @Test
    public void testTotalOnTimeMinutes() throws InterruptedException {
        heater.turnOn();
        Thread.sleep(100); // small delay
        heater.turnOff();
        
        long onTimeMinutes = heater.getTotalOnTimeMinutes();
        assertEquals(0, onTimeMinutes); // less than a minute
    }
    
    @Test
    public void testSetters() {
        heater.setId("D002");
        heater.setName("Novo Nome");
        heater.setBrand("NovaMarca");
        heater.setModel("H200");
        heater.setWattage(3000);
        
        assertEquals("D002", heater.getId());
        assertEquals("Novo Nome", heater.getName());
        assertEquals("NovaMarca", heater.getBrand());
        assertEquals("H200", heater.getModel());
        assertEquals(3000, heater.getWattage());
    }
    
    @Test
    public void testClone() {
        heater.turnOn();
        heater.turnOff();
        
        Heater cloned = heater.clone();
        
        assertEquals(heater.getId(), cloned.getId());
        assertEquals(heater.getName(), cloned.getName());
        assertEquals(heater.getState(), cloned.getState());
        assertEquals(heater.getActivationCount(), cloned.getActivationCount());
    }
    
    @Test
    public void testToString() {
        String result = heater.toString();
        assertNotNull(result);
        assertTrue(result.contains("Aquecedor Sala"));
        assertTrue(result.contains("OFF"));
    }
}

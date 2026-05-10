package devices.Sensors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TemperatureSensorTest {
    
    private TemperatureSensor sensor;
    
    @BeforeEach
    public void setUp() {
        sensor = new TemperatureSensor("S001", "Sensor Temperatura", "DHT", "DHT22");
    }
    
    @Test
    public void testTemperatureSensorCreation() {
        assertEquals("S001", sensor.getId());
        assertEquals("Sensor Temperatura", sensor.getName());
        assertEquals("DHT", sensor.getBrand());
        assertEquals("DHT22", sensor.getModel());
        assertEquals(0, sensor.getWattage()); // Sensors consume no power
    }
    
    @Test
    public void testSetTemperature() {
        sensor.setTemperature(25.5);
        assertEquals(25.5, sensor.getTemperature());
    }
    
    @Test
    public void testSetTemperature_Negative() {
        sensor.setTemperature(-10.0);
        assertEquals(-10.0, sensor.getTemperature());
    }
    
    @Test
    public void testSetTemperature_Zero() {
        sensor.setTemperature(0.0);
        assertEquals(0.0, sensor.getTemperature());
    }
    
    @Test
    public void testSetTemperature_HighValue() {
        sensor.setTemperature(50.8);
        assertEquals(50.8, sensor.getTemperature());
    }
    
    @Test
    public void testClone() {
        sensor.setTemperature(23.5);
        
        TemperatureSensor cloned = sensor.clone();
        
        assertEquals(sensor.getId(), cloned.getId());
        assertEquals(sensor.getName(), cloned.getName());
        assertEquals(sensor.getTemperature(), cloned.getTemperature());
        
        // Verify independence
        cloned.setTemperature(30.0);
        assertEquals(23.5, sensor.getTemperature());
        assertEquals(30.0, cloned.getTemperature());
    }
    
    @Test
    public void testSensorStateTransitions() {
        // Sensors don't use energy, so state management is inherited but unusual
        assertFalse(sensor.getState());
        sensor.turnOn();
        assertTrue(sensor.getState());
        sensor.turnOff();
        assertFalse(sensor.getState());
    }
}

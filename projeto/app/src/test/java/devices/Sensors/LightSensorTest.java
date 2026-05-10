package devices.Sensors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LightSensorTest {
    
    private LightSensor sensor;
    
    @BeforeEach
    public void setUp() {
        sensor = new LightSensor("S002", "Sensor Luz", "BH1750", "GY-30");
    }
    
    @Test
    public void testLightSensorCreation() {
        assertEquals("S002", sensor.getId());
        assertEquals("Sensor Luz", sensor.getName());
        assertEquals("BH1750", sensor.getBrand());
        assertEquals("GY-30", sensor.getModel());
        assertEquals(0, sensor.getWattage());
    }
    
    @Test
    public void testSetLuminosity() {
        sensor.setLuminosity(500.0);
        assertEquals(500.0, sensor.getLuminosity());
    }
    
    @Test
    public void testSetLuminosity_Various() {
        sensor.setLuminosity(0.0);
        assertEquals(0.0, sensor.getLuminosity()); // Dark
        
        sensor.setLuminosity(1000.0);
        assertEquals(1000.0, sensor.getLuminosity()); // Bright
        
        sensor.setLuminosity(250.5);
        assertEquals(250.5, sensor.getLuminosity()); // Partial light
    }
    
    @Test
    public void testClone() {
        sensor.setLuminosity(750.0);
        
        LightSensor cloned = sensor.clone();
        
        assertEquals(sensor.getId(), cloned.getId());
        assertEquals(sensor.getLuminosity(), cloned.getLuminosity());
        
        cloned.setLuminosity(100.0);
        assertEquals(750.0, sensor.getLuminosity());
        assertEquals(100.0, cloned.getLuminosity());
    }
}

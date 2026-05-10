package core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import devices.BinaryDevices.Heater;
import devices.PercentageDevices.Lamp;
import devices.Sensors.TemperatureSensor;
import devices.Sensors.LightSensor;
import place.House;
import place.Room;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for complex automation scenarios
 */
public class IntegrationTest {
    
    private House house;
    private Room livingRoom;
    private Heater heater;
    private Lamp lamp;
    private TemperatureSensor tempSensor;
    private LightSensor lightSensor;
    
    @BeforeEach
    public void setUp() {
        house = new House("H001", "Rua das Flores", "admin@email.com");
        livingRoom = new Room("R001", "Sala");
        
        heater = new Heater("D001", "Aquecedor", "Delonghi", "H100", 2000.0);
        lamp = new Lamp("D002", "Luminária", "Philips", "LED100", 15.0, 100, 3000);
        tempSensor = new TemperatureSensor("S001", "Temperatura", "DHT", "DHT22");
        lightSensor = new LightSensor("S002", "Luz", "BH1750", "GY-30");
        
        house.addRoom(livingRoom);
        livingRoom.addDevice(heater);
        livingRoom.addDevice(lamp);
        // We'll add sensors only when needed for specific tests
    }
    
    @Test
    public void testHouseStructureWithDevices() {
        // Verify room has been added to house
        assertEquals(1, house.getNumberOfRooms());
        assertTrue(house.hasRoom("R001"));
        
        // Verify devices have been added to room
        assertTrue(livingRoom.getNumberOfDevices() >= 2, "Should have at least 2 devices");
    }
    
    @Test
    public void testTemperatureBasedHeatingAutomation() {
        // Add sensor for this test
        livingRoom.addDevice(tempSensor);
        
        // Create an automation that turns on heater when temperature is low
        Condition lowTemperature = () -> tempSensor.getTemperature() < 15;
        Action turnOnHeater = () -> heater.turnOn();
        
        Automation heatingAuto = new Automation("Low Temp Heating", lowTemperature, turnOnHeater);
        
        // Temperature too high
        tempSensor.setTemperature(20);
        assertFalse(heatingAuto.checkAndExecute());
        assertFalse(heater.getState());
        
        // Temperature drops
        tempSensor.setTemperature(10);
        assertTrue(heatingAuto.checkAndExecute());
        assertTrue(heater.getState());
    }
    
    @Test
    public void testLightBasedLampAutomation() {
        // Add sensor for this test
        livingRoom.addDevice(lightSensor);
        
        // Create an automation that turns on lamp when it's dark
        Condition isDark = () -> lightSensor.getLuminosity() < 100;
        Action turnOnLamp = () -> lamp.setLevel(100);
        
        Automation lightAuto = new Automation("Auto Lights", isDark, turnOnLamp);
        
        // Bright outside
        lightSensor.setLuminosity(500);
        assertFalse(lightAuto.checkAndExecute());
        assertEquals(100, lamp.getLevel()); // Already at 100 from setup
        
        // Dark outside
        lightSensor.setLuminosity(50);
        assertTrue(lightAuto.checkAndExecute());
        assertEquals(100, lamp.getLevel());
    }
    
    @Test
    public void testScenarioWithMultipleDevices() {
        // Create a "Dinner" scenario that sets mood lighting and heating
        java.util.List<Action> dinnerActions = new java.util.ArrayList<>();
        dinnerActions.add(() -> lamp.setLevel(50));    // Dim lighting
        dinnerActions.add(() -> heater.setWattage(1500)); // Reduce heating
        
        Scenario dinnerScenario = new Scenario("Dinner Mode", "Relaxing dinner settings", dinnerActions);
        
        dinnerScenario.execute();
        
        assertEquals(50, lamp.getLevel());
        assertEquals(1500, heater.getWattage());
    }
    
    @Test
    public void testMultipleAutomationsInSequence() {
        java.util.List<Automation> automations = new java.util.ArrayList<>();
        
        // Automation 1: Heat if cold
        Condition cold = () -> tempSensor.getTemperature() < 18;
        automations.add(new Automation("Heat", cold, () -> heater.turnOn()));
        
        // Automation 2: Light if dark
        Condition dark = () -> lightSensor.getLuminosity() < 200;
        automations.add(new Automation("Light", dark, () -> lamp.setLevel(100)));
        
        tempSensor.setTemperature(10);
        lightSensor.setLuminosity(50);
        
        int executedCount = 0;
        for (Automation auto : automations) {
            if (auto.checkAndExecute()) {
                executedCount++;
            }
        }
        
        assertEquals(2, executedCount);
        assertTrue(heater.getState());
        assertEquals(100, lamp.getLevel());
    }
    
    @Test
    public void testEnergyConsumption() {
        // Turn on devices
        heater.turnOn();
        lamp.setLevel(50);
        
        // Verify both devices are turned on
        assertTrue(heater.getState());
        assertTrue(lamp.getState());
        
        // Heater should consume 2000W
        assertEquals(2000, heater.getWattage());
    }
    
    @Test
    public void testDeviceCloning() {
        heater.turnOn();
        heater.turnOff();
        
        Heater clonedHeater = heater.clone();
        
        assertNotSame(heater, clonedHeater);
        assertEquals(heater.getActivationCount(), clonedHeater.getActivationCount());
        assertEquals(heater.getState(), clonedHeater.getState());
    }
    
    @Test
    public void testComplexAutomationCondition() {
        // Add sensors for this test
        livingRoom.addDevice(tempSensor);
        livingRoom.addDevice(lightSensor);
        
        // Automation that checks multiple conditions
        Condition complexCondition = () -> 
            tempSensor.getTemperature() < 18 && 
            lightSensor.getLuminosity() < 200;
        
        Automation complexAuto = new Automation("Complex", complexCondition, 
            () -> {
                heater.turnOn();
                lamp.setLevel(100);
            });
        
        // Only one condition met
        tempSensor.setTemperature(10);
        lightSensor.setLuminosity(300);
        assertFalse(complexAuto.checkAndExecute());
        
        // Both conditions met
        lightSensor.setLuminosity(100);
        assertTrue(complexAuto.checkAndExecute());
        assertTrue(heater.getState());
        assertEquals(100, lamp.getLevel());
    }
}

package core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ScenarioTest {
    
    private Scenario scenario;
    private List<Action> actions;
    
    @BeforeEach
    public void setUp() {
        actions = new ArrayList<>();
        scenario = new Scenario("Leave Home", "Routine when leaving", actions);
    }
    
    @Test
    public void testScenarioCreation() {
        assertEquals("Leave Home", scenario.getName());
        assertEquals("Routine when leaving", scenario.getDescription());
    }
    
    @Test
    public void testScenarioCreation_WithoutDescription() {
        Scenario simple = new Scenario("Sleep", actions);
        assertEquals("Sleep", simple.getName());
        assertEquals("", simple.getDescription());
    }
    
    @Test
    public void testExecuteEmptyScenario() {
        scenario.execute(); // Should not throw
    }
    
    @Test
    public void testExecuteSingleAction() {
        boolean[] executed = {false};
        List<Action> scenarioActions = new ArrayList<>();
        scenarioActions.add(() -> executed[0] = true);
        Scenario singleAction = new Scenario("Single", scenarioActions);
        
        singleAction.execute();
        assertTrue(executed[0]);
    }
    
    @Test
    public void testExecuteMultipleActions() {
        int[] executionCount = {0};
        List<Action> scenarioActions = new ArrayList<>();
        
        scenarioActions.add(() -> executionCount[0]++);
        scenarioActions.add(() -> executionCount[0]++);
        scenarioActions.add(() -> executionCount[0]++);
        
        Scenario multiAction = new Scenario("Multiple", scenarioActions);
        multiAction.execute();
        assertEquals(3, executionCount[0]);
    }
    
    @Test
    public void testExecuteActionsInOrder() {
        StringBuilder order = new StringBuilder();
        List<Action> scenarioActions = new ArrayList<>();
        
        scenarioActions.add(() -> order.append("1"));
        scenarioActions.add(() -> order.append("2"));
        scenarioActions.add(() -> order.append("3"));
        
        Scenario orderedActions = new Scenario("Ordered", scenarioActions);
        orderedActions.execute();
        assertEquals("123", order.toString());
    }
    
    @Test
    public void testScenarioIndependence() {
        int[] counter1 = {0};
        int[] counter2 = {0};
        
        List<Action> actions1 = new ArrayList<>();
        actions1.add(() -> counter1[0]++);
        Scenario scenario1 = new Scenario("Scenario1", actions1);
        
        List<Action> actions2 = new ArrayList<>();
        actions2.add(() -> counter2[0]++);
        actions2.add(() -> counter2[0]++);
        Scenario scenario2 = new Scenario("Scenario2", actions2);
        
        scenario1.execute();
        assertEquals(1, counter1[0]);
        assertEquals(0, counter2[0]);
        
        scenario2.execute();
        assertEquals(1, counter1[0]);
        assertEquals(2, counter2[0]);
    }
    
    @Test
    public void testToString_WithDescription() {
        String result = scenario.toString();
        assertTrue(result.contains("Leave Home"));
        assertTrue(result.contains("Routine when leaving"));
    }
    
    @Test
    public void testToString_WithoutDescription() {
        Scenario simple = new Scenario("Sleep", new ArrayList<>());
        String result = simple.toString();
        assertEquals("Sleep", result);
    }
    
    @Test
    public void testScenarioWithComplexActions() {
        int[] lights = {0};
        int[] heating = {0};
        int[] blinds = {0};
        
        List<Action> complexActions = new ArrayList<>();
        complexActions.add(() -> lights[0] = 100);
        complexActions.add(() -> heating[0] = 21);
        complexActions.add(() -> blinds[0] = 50);
        
        Scenario complex = new Scenario("Complex", complexActions);
        complex.execute();
        
        assertEquals(100, lights[0]);
        assertEquals(21, heating[0]);
        assertEquals(50, blinds[0]);
    }
}

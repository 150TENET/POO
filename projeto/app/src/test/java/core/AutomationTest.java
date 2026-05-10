package core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AutomationTest {
    
    private Automation automation;
    private boolean conditionMet;
    private boolean actionExecuted;
    
    @BeforeEach
    public void setUp() {
        conditionMet = false;
        actionExecuted = false;
        
        // Create a simple automation with mock condition and action
        Condition condition = () -> conditionMet;
        Action action = () -> actionExecuted = true;
        
        automation = new Automation("Heating Automation", condition, action);
    }
    
    @Test
    public void testAutomationCreation() {
        assertNotNull(automation);
        assertEquals("Heating Automation", automation.getName());
        assertNotNull(automation.getCondition());
        assertNotNull(automation.getAction());
    }
    
    @Test
    public void testCheckAndExecute_ConditionTrue() {
        conditionMet = true;
        boolean executed = automation.checkAndExecute();
        
        assertTrue(executed);
        assertTrue(actionExecuted);
    }
    
    @Test
    public void testCheckAndExecute_ConditionFalse() {
        conditionMet = false;
        boolean executed = automation.checkAndExecute();
        
        assertFalse(executed);
        assertFalse(actionExecuted);
    }
    
    @Test
    public void testCheckAndExecute_MultipleExecutions() {
        // Count how many times action is executed
        int[] executionCount = {0};
        Action countingAction = () -> executionCount[0]++;
        Condition trueCondition = () -> true;
        
        Automation auto = new Automation("Test", trueCondition, countingAction);
        
        auto.checkAndExecute();
        auto.checkAndExecute();
        auto.checkAndExecute();
        
        assertEquals(3, executionCount[0]);
    }
    
    @Test
    public void testAutomationName() {
        assertEquals("Heating Automation", automation.getName());
    }
    
    @Test
    public void testToString() {
        String result = automation.toString();
        assertNotNull(result);
        assertTrue(result.contains("Heating Automation"));
    }
    
    @Test
    public void testComplexCondition() {
        int[] temperature = {20};
        Condition temperatureCondition = () -> temperature[0] > 25;
        Action heatingAction = () -> {};
        
        Automation heatingAuto = new Automation("Heating", temperatureCondition, heatingAction);
        
        assertFalse(heatingAuto.checkAndExecute()); // 20 is not > 25
        
        temperature[0] = 30;
        assertTrue(heatingAuto.checkAndExecute()); // 30 is > 25
    }
    
    @Test
    public void testStatefulAction() {
        int[] counter = {0};
        Condition always = () -> true;
        Action increment = () -> counter[0]++;
        
        Automation auto = new Automation("Counter", always, increment);
        
        for (int i = 0; i < 5; i++) {
            auto.checkAndExecute();
        }
        
        assertEquals(5, counter[0]);
    }
}

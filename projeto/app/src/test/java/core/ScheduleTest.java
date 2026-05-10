package core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class ScheduleTest {
    
    private Schedule schedule;
    private boolean actionExecuted;
    private LocalTime scheduleTime;
    
    @BeforeEach
    public void setUp() {
        actionExecuted = false;
        scheduleTime = LocalTime.of(10, 30); // 10:30 AM
        
        Action action = () -> actionExecuted = true;
        schedule = new Schedule("Morning Routine", scheduleTime, true, action);
    }
    
    @Test
    public void testScheduleCreation() {
        assertEquals("Morning Routine", schedule.getName());
        assertEquals(scheduleTime, schedule.getTime());
        assertTrue(schedule.isRecurring());
    }
    
    @Test
    public void testScheduleCreation_NonRecurring() {
        Action action = () -> {};
        Schedule nonRecurring = new Schedule("OneTime Event", LocalTime.of(14, 0), false, action);
        
        assertFalse(nonRecurring.isRecurring());
    }
    
    @Test
    public void testShouldRun_ExactTime() {
        LocalTime exactTime = LocalTime.of(10, 30, 0);
        assertTrue(schedule.shouldRun(exactTime));
    }
    
    @Test
    public void testShouldRun_WithinWindow() {
        // Within 1 minute window (60 seconds)
        LocalTime withinWindow = LocalTime.of(10, 30, 30);
        assertTrue(schedule.shouldRun(withinWindow));
        
        LocalTime withinWindow2 = LocalTime.of(10, 29, 30);
        assertTrue(schedule.shouldRun(withinWindow2));
    }
    
    @Test
    public void testShouldRun_OutsideWindow() {
        // More than 1 minute away
        LocalTime outsideWindow = LocalTime.of(10, 32, 0);
        assertFalse(schedule.shouldRun(outsideWindow));
        
        LocalTime outsideWindow2 = LocalTime.of(10, 28, 0);
        assertFalse(schedule.shouldRun(outsideWindow2));
    }
    
    @Test
    public void testExecute_Recurring() {
        assertTrue(schedule.shouldRun(scheduleTime));
        schedule.execute();
        assertTrue(actionExecuted);
        
        // Should still be able to execute (it's recurring)
        actionExecuted = false;
        assertTrue(schedule.shouldRun(scheduleTime));
    }
    
    @Test
    public void testExecute_NonRecurring() {
        Action action = () -> actionExecuted = true;
        Schedule oneTime = new Schedule("OneTime", scheduleTime, false, action);
        
        assertTrue(oneTime.shouldRun(scheduleTime));
        oneTime.execute();
        assertTrue(actionExecuted);
        
        // Should NOT execute again for same day
        actionExecuted = false;
        assertFalse(oneTime.shouldRun(scheduleTime));
    }
    
    @Test
    public void testResetDay() {
        Action action = () -> {};
        Schedule oneTime = new Schedule("OneTime", scheduleTime, false, action);
        
        oneTime.execute();
        assertFalse(oneTime.shouldRun(scheduleTime));
        
        oneTime.resetDay();
        assertTrue(oneTime.shouldRun(scheduleTime));
    }
    
    @Test
    public void testBackwardsCompatibleConstructor() {
        Action action = () -> {};
        Schedule compat = new Schedule("Test", LocalTime.of(12, 0), action);
        
        assertTrue(compat.isRecurring()); // Should default to recurring
    }
    
    @Test
    public void testToString() {
        String result = schedule.toString();
        assertNotNull(result);
        assertTrue(result.contains("Morning Routine"));
        assertTrue(result.contains("10:30"));
    }
    
    @Test
    public void testMidnightWrap() {
        // Test edge case near midnight
        LocalTime late = LocalTime.of(23, 59, 30);
        Schedule lateSchedule = new Schedule("Late", late, true, () -> {});
        
        LocalTime early = LocalTime.of(0, 0, 30);
        assertTrue(lateSchedule.shouldRun(early)); // Should be within window
    }
    
    @Test
    public void testMultipleExecutions() {
        int[] executeCount = {0};
        Action countingAction = () -> executeCount[0]++;
        Schedule recurring = new Schedule("Recurring", scheduleTime, true, countingAction);
        
        recurring.execute();
        recurring.execute();
        recurring.execute();
        
        assertEquals(3, executeCount[0]);
    }
}

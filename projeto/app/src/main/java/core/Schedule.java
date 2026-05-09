package core;

import java.io.Serializable;
import java.time.LocalTime;

/**
 * A Schedule runs an Action at a specific time of day.
 *
 * Because the simulated clock advances in steps (e.g. 60 minutes at once),
 * {@link #shouldRun(LocalTime)} accepts any time within a ±1-minute window
 * of the target so that schedules are not silently skipped.
 *
 * If {@code recurring} is false the schedule marks itself as done after
 * the first execution; if true it fires every day at the same time.
 */
public class Schedule implements Serializable {

    private String    name;
    private LocalTime time;
    private boolean   recurring;
    private Action    action;
    private boolean   executedToday; // reset each simulated day

    public Schedule(String name, LocalTime time, boolean recurring, Action action) {
        this.name          = name;
        this.time          = time;
        this.recurring     = recurring;
        this.action        = action;
        this.executedToday = false;
    }

    /** Backwards-compatible constructor (assumes recurring = true). */
    public Schedule(String name, LocalTime time, Action action) {
        this(name, time, true, action);
    }

    /**
     * Returns true when {@code now} is within 1 minute of the trigger time
     * and (if not recurring) has not already executed today.
     */
    public boolean shouldRun(LocalTime now) {
        if (!recurring && executedToday) return false;
        long diff = Math.abs(now.toSecondOfDay() - time.toSecondOfDay());
        // wrap-around at midnight
        diff = Math.min(diff, 86400 - diff);
        return diff <= 60; // within 60 seconds = 1 minute window
    }

    public void execute() {
        action.execute();
        if (!recurring) executedToday = true;
    }

    /** Call once per simulated day to reset the one-shot guard. */
    public void resetDay() { executedToday = false; }

    public String    getName()      { return name; }
    public LocalTime getTime()      { return time; }
    public boolean   isRecurring()  { return recurring; }

    @Override
    public String toString() {
        return name + " @ " + time + (recurring ? " (diário)" : " (único)");
    }
}
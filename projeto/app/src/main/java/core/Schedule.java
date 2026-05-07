package core;

import java.time.LocalTime;

public class Schedule {

    private String name;
    private LocalTime time;
    private Action action;

    public Schedule(String name, LocalTime time, Action action) {
        this.name = name;
        this.time = time;
        this.action = action;
    }

    public boolean shouldRun(LocalTime now) {
        return now.equals(time);
    }

    public void execute() {
        action.execute();
    }

    public String getName() {
        return name;
    }
}
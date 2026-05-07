package core;

import java.util.List;

public class Scenario {

    private String name;
    private List<Action> actions;

    public Scenario(String name, List<Action> actions) {
        this.name = name;
        this.actions = actions;
    }

    public void execute() {

        for (Action a : actions) {
            a.execute();
        }
    }

    public String getName() {
        return name;
    }
}
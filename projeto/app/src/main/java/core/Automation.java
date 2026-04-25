package core;

public class Automation {

    private String name;
    private Condition condition;
    private Action action;

    public Automation(String name, Condition condition, Action action) {
        this.name = name;
        this.condition = condition;
        this.action = action;
    }

    public void checkAndExecute() {
        if (condition.evaluate()) {
            action.execute();
        }
    }

    public String getName() {
        return name;
    }
}
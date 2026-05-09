package core;

import java.io.Serializable;

/**
 * An Automation pairs a Condition with an Action.
 * When the condition is satisfied, the action is executed automatically.
 */
public class Automation implements Serializable {

    private String    name;
    private Condition condition;
    private Action    action;

    public Automation(String name, Condition condition, Action action) {
        this.name      = name;
        this.condition = condition;
        this.action    = action;
    }

    /**
     * Evaluates the condition and executes the action if true.
     * @return true if the action was executed.
     */
    public boolean checkAndExecute() {
        if (condition.evaluate()) {
            action.execute();
            return true;
        }
        return false;
    }

    public String    getName()      { return name; }
    public Condition getCondition() { return condition; }
    public Action    getAction()    { return action; }

    @Override
    public String toString() {
        return "Automation[" + name + "]";
    }
}
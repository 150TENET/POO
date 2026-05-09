package core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A Scenario groups several Actions that are executed together.
 * Examples: "Sair de Casa", "Acordar", "Jantar com Amigos", "Deitar".
 */
public class Scenario implements Serializable {

    private String       name;
    private String       description;
    private List<Action> actions;

    public Scenario(String name, String description, List<Action> actions) {
        this.name        = name;
        this.description = description;
        this.actions     = new ArrayList<>(actions);
    }

    /** Backwards-compatible constructor without description. */
    public Scenario(String name, List<Action> actions) {
        this(name, "", actions);
    }

    public void execute() {
        for (Action a : actions) a.execute();
    }

    public String getName()        { return name; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return name + (description.isBlank() ? "" : " - " + description);
    }
}
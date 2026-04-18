package user;

import java.util.ArrayList;
import java.util.List;

public class StandardUser extends User {
    private List<String> scenarios;

    public StandardUser(String email, String password) {
        super(email, password);
        this.scenarios = new ArrayList<>();
    }

    public StandardUser(StandardUser other) {
        super(other);
        this.scenarios = new ArrayList<>(other.scenarios);
    }

    public void createScenario(String scenarioName) {
        scenarios.add(scenarioName);
    }

    public List<String> getScenarios() {
        return new ArrayList<>(scenarios);
    }

    @Override
    public String getType() {
        return "Standard User";
    }

    @Override
    public StandardUser clone() {
        return new StandardUser(this);
    }
}
package core;

import java.util.List;

import devices.Curtain;

public class CloseCurtainsAction implements Action {

    private List<Curtain> curtains;

    public CloseCurtainsAction(List<Curtain> curtains) {
        this.curtains = curtains;
    }

    @Override
    public void execute() {
        for (Curtain c : curtains) {
            c.turnOff();
        }
    }
}
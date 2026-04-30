package core;

import java.util.List;

import devices.PercentageDevices.Lamp;

public class TurnOnLightsAction implements Action {

    private List<Lamp> lamps;

    public TurnOnLightsAction(List<Lamp> lamps) {
        this.lamps = lamps;
    }

    @Override
    public void execute() {
        for (Lamp l : lamps) {
            l.turnOn();
        }
    }
}
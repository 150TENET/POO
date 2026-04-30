package core;

import devices.BinaryDevices.SmartPlug;

public class TurnOnHeaterAction implements Action {

    private SmartPlug plug;

    public TurnOnHeaterAction(SmartPlug plug) {
        this.plug = plug;
    }

    @Override
    public void execute() {
        plug.turnOn();
    }
}
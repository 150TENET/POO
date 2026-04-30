package devices.Sensors;

import devices.Device;

public final class MotionSensor extends Device {

    private boolean motionDetected;

    public MotionSensor(String id, String name, String brand, String model) {
        super(id, name, brand, model, 0);
    }
    
    public MotionSensor(MotionSensor other) {
        super(other);
        this.motionDetected = other.motionDetected;
    }

    public void setMotion(boolean motion) {
        this.motionDetected = motion;
    }

    public boolean isMotionDetected() {
        return motionDetected;
    }

    @Override
    public MotionSensor clone() {
        return new MotionSensor(this);
    }
}
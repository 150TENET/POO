package devices.Sensors;

import devices.Sensor;

public final class MotionSensor extends Sensor {

    private boolean motionDetected;

    public MotionSensor(String id, String name, String brand, String model) {
        super(id, name, brand, model);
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
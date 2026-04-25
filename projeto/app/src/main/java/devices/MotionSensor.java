package devices;

public abstract class MotionSensor extends Device {

    private boolean motionDetected;

    public MotionSensor(String id, String brand, String model) {
        super(id, brand, model, 0);
    }

    public void setMotion(boolean motion) {
        this.motionDetected = motion;
    }

    public boolean isMotionDetected() {
        return motionDetected;
    }

    @Override
    public void turnOn() { setOn(true); }

    @Override
    public void turnOff() { setOn(false); }

    public String getStatus() {
        return motionDetected ? "Movimento detetado" : "Sem movimento";
    }
}
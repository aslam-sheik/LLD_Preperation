package Pttern_SOLID.liskov_Good_Code;

public class bike implements engine_vehicle {
    private boolean moving = false;

    @Override
    public void start() {
        startEngine();
        System.out.println("bike is started");
    }

    @Override
    public void stop() {
        stopEngine();
        System.out.println("bike is stopping");
    }

    @Override
    public void move() {
        if (moving) {
            System.out.println("bike is moving");
        }
    }

    public void startEngine() {
        moving = true;
            System.out.println("bike is starting");
    }

    public void stopEngine() {
        moving = false;
            System.out.println("bike is stopping");
    }
}

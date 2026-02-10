package Factory_Pattern;

public class Truck implements Vehicle {
    @Override
    public void start() {
        System.out.println("Truck is starting");
    }
    @Override
    public void stop() {
        System.out.println("Truck is stopped");
    }

    @Override
    public void diaplay() {
        System.out.println("Truck is diaplaying");
    }
}

package Factory_Pattern;

public class Bike implements Vehicle {
    @Override
    public void diaplay() {
        System.out.println("Bike is diaplaying");
    }
    @Override
    public void stop() {
        System.out.println("Bike is stopping");
    }
    @Override
    public void start() {
        System.out.println("Bike is starting");
    }
}

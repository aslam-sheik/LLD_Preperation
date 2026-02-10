package Factory_Pattern;

public class Car implements Vehicle {
    @Override
    public void diaplay() {
        System.out.println("I am car");
    }

    @Override
    public void start() {
        System.out.println("Car is Started");
    }

    @Override
    public void stop() {
        System.out.println("Car is Stopped");
    }

}
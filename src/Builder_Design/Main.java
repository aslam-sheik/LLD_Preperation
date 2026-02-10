package Builder_Design;

public class Main {
    public static void main(String[] args) {
        Car.CarBuilder builder =  new Car.CarBuilder();
        Car car = builder.setEngine("v8").setWheels(4).setSeats(5).setColor("black").build();
        System.out.println(car);
    }
}

package Abstract_Factory;

public class Main {
    public static void main(String[] args) {
        Car_Brand_Factory obj = new Audi_Factory();
        obj.createEngine();
        vehicle obj1 = obj.createVehicle();
        obj1.name();
    }
}

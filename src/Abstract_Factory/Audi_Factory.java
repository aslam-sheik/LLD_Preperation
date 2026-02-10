package Abstract_Factory;

public class Audi_Factory implements Car_Brand_Factory{

    @Override
    public vehicle createVehicle() {
        System.out.println("Audi_Factory");
        return new AudiCar();
    }

    @Override
    public Engine createEngine() {
        System.out.println("Audi_Engine");
        return new AudiEngine();
    }
}

package Abstract_Factory;

public class BMW_Car_Factory implements Car_Brand_Factory{

    @Override
    public vehicle createVehicle() {
        return new BMW_Car();
    }

    @Override
    public Engine createEngine() {
        return new BMW_Engine();
    }
}

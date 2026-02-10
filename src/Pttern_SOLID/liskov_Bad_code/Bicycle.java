package Pttern_SOLID.liskov_Bad_code;

public class Bicycle implements Blue_Print{

    @Override
    public void engineON() {
        throw  new AssertionError("i didnt have a engine");
    }

    @Override
    public void engineOFF() {
        throw  new AssertionError("i didnt have a engine");
    }

    @Override
    public void accelerate() {
        System.out.println("getting speed");
    }

    @Override
    public void brakesApplied() {
        System.out.println("Brakes Applied");
    }
}

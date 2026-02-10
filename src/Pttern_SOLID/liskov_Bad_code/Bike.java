package Pttern_SOLID.liskov_Bad_code;

public class Bike implements Blue_Print{
    @Override
    public void engineON() {
        System.out.println("Bike engine ON");
    }
    @Override
    public void engineOFF(){
        System.out.println("Engine OFF");
    }
    @Override
    public void brakesApplied(){
        System.out.println("Brakes Applied");
    }
    @Override
    public void accelerate(){
        System.out.println("Accelerate");
    }

}

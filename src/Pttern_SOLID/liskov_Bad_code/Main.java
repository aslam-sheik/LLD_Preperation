package Pttern_SOLID.liskov_Bad_code;

public class Main {
    public static void main(String[] args) {
        Bike bike = new Bike();
        bike.engineON();
        bike.accelerate();
        bike.brakesApplied();
        bike.engineOFF();

        Bicycle bicycle = new Bicycle();
        bicycle.engineON();
        bicycle.accelerate();
        bicycle.brakesApplied();
        bicycle.engineOFF();
    }
}

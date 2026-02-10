package Pttern_SOLID.liskov_Good_Code;

public class Main {
    public static void main(String[] args) {
        cycle c = new cycle();
        c.start();
        c.stop();
        c.move();

        bike b = new bike();
        b.start();
        b.stop();
        b.move();

    }
}

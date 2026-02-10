package Factory_Pattern;

public class Main {
    public static void main(String[] args) {
        Vehicle v1 = Object_Factory.getObject("car");
        v1.diaplay();
    }
}

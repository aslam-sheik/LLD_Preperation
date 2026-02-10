package Factory_Pattern;

public class Object_Factory {
    static  Vehicle getObject(String type) {
        if(type.equalsIgnoreCase("car")){
            return new Car();
        }
        if(type.equalsIgnoreCase("Bike")){
            return new Bike();
        }
        if(type.equalsIgnoreCase("truck")){
            return new Truck();
        }
        throw new IllegalArgumentException("No such object type");
    }
}

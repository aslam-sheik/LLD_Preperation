package Builder_Design;

public class Car {
    private String Engine;
    private int wheels;
    private int seats;
    private String color;
    private boolean sunroof;
    private Car(CarBuilder builder){
       this.Engine =  builder.Engine;
       this.wheels =  builder.wheels;
       this.seats =  builder.seats;
       this.color =  builder.color;
       this.sunroof =  builder.sunroof;
    }

    public String getEngine() {
        return Engine;
    }

    public int getWheels() {
        return wheels;
    }

    public int getSeats() {
        return seats;
    }

    public String getColor() {
        return color;
    }

    public boolean isSunroof() {
        return sunroof;
    }
    public String toString(){
        return "Car[engine ="+Engine+" wheel ="+wheels+" seats ="+seats+" color ="+color+"]";
    }


    public static class CarBuilder{
        private String Engine;
        private int wheels = 4;
        private int seats = 5;
        private String color = "black";
        private boolean sunroof = false;
        public CarBuilder setEngine(String Engine) {
            this.Engine = Engine;
            return this;
        }
        public CarBuilder setWheels(int wheels) {
            this.wheels = wheels;
            return this;
        }
        public CarBuilder setSeats(int seats) {
            this.seats = seats;
            return this;
        }
        public CarBuilder setColor(String color) {
            this.color = color;
            return this;
        }
        public CarBuilder setSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }
        public Car build(){
            return new Car(this);
        }
    }
}

package TAXI_LLD;

public class Customer {
    private int CustomerID;
    private char PickPoint;
    private char DropPoint;
    private int pTime;

    public Customer(int CustomerID, char PickPoint, char DropPoint, int pTime){
        this.CustomerID = CustomerID;
        this.PickPoint = PickPoint;
        this.DropPoint = DropPoint;
        this.pTime = pTime;
    }

    public int getCustomerID() {
        return CustomerID;
    }

    public char getPickPoint() {
        return PickPoint;
    }

    public char getDropPoint() {
        return DropPoint;
    }

    public int getpTime() {
        return pTime;
    }
}

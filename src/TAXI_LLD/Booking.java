package TAXI_LLD;

public class Booking {
    private int bookingid;
    private int dropTime;
    private int charge;
    private Customer customer;

    public Booking(int bookingid, int dropTime, int charge, Customer customer) {
        this.bookingid = bookingid;
        this.dropTime = dropTime;
        this.charge = charge;
        this.customer = customer;
    }

    public int getBookingid() {
        return bookingid;
    }

    public int getDropTime() {
        return dropTime;
    }

    public int getCharge() {
        return charge;
    }

    public Customer getCustomer() {
        return customer;
    }
}

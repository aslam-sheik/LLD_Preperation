package TAXI_LLD;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int taxiID;
    private char Cspot;
    private int freetime;
    private int earnings;
    private List<Booking> bookings;

    public Taxi(int taxiID) {
        this.taxiID = taxiID;
        this.Cspot = 'A';
        this.freetime = 0;
        this.earnings = 0;
        this.bookings = new ArrayList<>();
    }

    public int getTaxiID() {
        return taxiID;
    }

    public char getSpot() {
        return Cspot;
    }

    public int getFreetime() {
        return freetime;
    }

    public int getEarnings() {
        return earnings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public boolean isfree(int pickuptime,int pickup){
        int travel_time = Math.abs(pickup - Cspot);
         return (freetime+travel_time<=pickuptime);
    }
    public void assignBooking(Booking b){
        bookings.add(b);
    }
}

package TAXI_LLD;

import java.util.ArrayList;
import java.util.List;

public class Booking_System {
    private List<Taxi> taxies;
    int bookingID = 1 ;

    Booking_System(int taxiCount){
        taxies = new ArrayList<>();
        for (int i = 1; i <= taxiCount; i++) {
            taxies.add(new Taxi(i));
        }
    }

    private int caculateCharges(char pickPoint, char dropPoint){
        int distance = Math.abs(pickPoint-dropPoint)*15;
        int charges = 100;
        distance -= 5;
        charges += distance*10;
        return charges;
    }

    Taxi FindTaxi(char pickPoint, int picktime){
       List<Taxi> freeTaxi = new ArrayList<>();
       for(Taxi taxi : taxies){
           if(taxi.isfree(pickPoint,picktime)){
               freeTaxi.add(taxi);
           }
       }

       if(freeTaxi.isEmpty()) return null;


       int min = Integer.MAX_VALUE;
       for(Taxi t : freeTaxi){
           int distance = Math.abs(pickPoint - t.getSpot());
           min = Math.min(min, distance);
       }
       List<Taxi> closest = new ArrayList<>();
       for(Taxi t : freeTaxi){
           if(Math.abs(pickPoint-t.getSpot()) == min) {
               closest.add(t);
           }
       }

       Taxi selected = closest.get(0);
       for(Taxi t : closest){
           if(selected.getEarnings() > t.getEarnings()){
               selected = t;
           }
       } return selected;
    }

    void bookTaxi(Customer c){
        Taxi selected = FindTaxi(c.getPickPoint(), c.getpTime());

        if(selected == null) {
            System.out.println("No taxi found");
            return;
        }
            int travelTime = Math.abs(c.getpTime() - c.getDropPoint());
            int dropTime = c.getpTime() + travelTime;
            int charges = caculateCharges(c.getPickPoint(), c.getDropPoint());

        Booking booking = new Booking(bookingID,dropTime,charges,c);
        bookingID++;
    }
}

package com.hotel.repo;

import java.util.ArrayList;
import com.hotel.model.Booking;

public class BookingRepo {
    
    private ArrayList<Booking> bookings = new ArrayList<>();

    public void add(Booking booking){
        bookings.add(booking);
    }

    public Booking findByid(int id){
        for(Booking booking : bookings){
            if(booking.getBookingid() == id){
                return booking;
            }
        }

        return null;
    }

    public ArrayList<Booking> findAll(){
        return bookings;
    }


}

package com.hotel.model;

public class Booking{

    private int bookingid;
    private Guest guest;
    private Room room;
    private boolean cancelled;

    public Booking(int bookingid, Guest guest, Room room){
        this.bookingid = bookingid;
        this.guest = guest;
        this.room = room;
        this.cancelled = false;
    }

    public int getBookingid(){
        return bookingid;
    }

    public Guest getGuest(){
        return guest;
    }

    public Room getRoom(){
        return room;
    }

    public boolean isCancelled(){
        return cancelled;
    }

    public void cancel(){
        cancelled = true;
    }


}
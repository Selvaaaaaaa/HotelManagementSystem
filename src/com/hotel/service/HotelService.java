package com.hotel.service;

import com.hotel.repo.BookingRepo;
import com.hotel.repo.GuestRepo;
import com.hotel.repo.RoomRepo;



import java.util.ArrayList;

import com.hotel.model.*;

public class HotelService {
    
    private RoomRepo rooms;
    private GuestRepo guests;
    private BookingRepo bookings;
    int nextid = 1;

    public HotelService(RoomRepo rooms, GuestRepo guests, BookingRepo bookings){
        this.rooms = rooms;
        this.guests = guests;
        this.bookings = bookings;
    }

    public boolean addRoom(Room room){

        if(room.getRoomNumber() <= 0 || room.getType().isBlank() || room.getPrice() <= 0 || !room.isAvailable()){
            return false;
        }

        if(rooms.findByid(room.getRoomNumber()) != null){
            return false;

        }

        rooms.add(room);
        return true;


    }

    public boolean registerGuest(Guest guest){
        if(guest.getGuestid() <= 0 || guest.getName().isBlank()){
            return false;
        }

        if(guests.findByid(guest.getGuestid()) != null){
            return false;
        }

        guests.add(guest);
        return true;
    }

    public ArrayList<Guest> viewGuests(){
        return guests.findAll();
    }

    public ArrayList<Room> viewRooms() {
        return rooms.findAll();
    }

    public ArrayList<Booking> viewBookedRooms(){
        return bookings.findAll();
    }



    public boolean bookRoom(int guestid, int roomNumber){

        Guest guest = guests.findByid(guestid);
        Room room = rooms.findByid(roomNumber);

        if(guest == null || room == null){
            return false;
        }

        if(!room.isAvailable()){
            return false;
        }


        Booking newBooking = new Booking(nextid, guest, room);
        bookings.add(newBooking);
        room.setAvailable(false);
        nextid++;

        return true;

    }

    public boolean cancelBooking(int BookingId){

        Booking booking = bookings.findByid(BookingId);

        if(booking == null){
            return false;
        }

        if(booking.isCancelled()){
            return false;
        }

        booking.cancel();

        booking.getRoom().setAvailable(true);


        return true;

    }



}

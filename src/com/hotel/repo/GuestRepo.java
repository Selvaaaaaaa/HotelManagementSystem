package com.hotel.repo;

import java.util.ArrayList;

import com.hotel.model.Guest;

public class GuestRepo {
    
    private ArrayList<Guest> guests = new ArrayList<>();

    public void add(Guest guest){
        guests.add(guest);
    }

    public Guest findByid(int id){
        for(Guest guest : guests){
            if(guest.getGuestid() == id){
                return guest;
            }
        }

        return null;
    }

    public ArrayList<Guest> findAll(){
        return guests;
    }
}

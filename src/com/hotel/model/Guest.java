package com.hotel.model;

public class Guest {
    
    private int guestid;
    private String name;

    public Guest(int guestid, String name){
        this.guestid = guestid;
        this.name = name;
    }

    public int getGuestid(){
        return guestid;
    } 

    public String getName(){
        return name;
    }
}

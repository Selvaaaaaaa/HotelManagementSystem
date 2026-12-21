package com.hotel;

import com.hotel.cli.HotelCli;
import com.hotel.repo.BookingRepo;
import com.hotel.repo.GuestRepo;
import com.hotel.repo.RoomRepo;
import com.hotel.service.HotelService;

public class Main {
    public static void main(String[] args) {
        
        BookingRepo bookingRepo = new BookingRepo();
        GuestRepo guestRepo = new GuestRepo();
        RoomRepo roomRepo = new RoomRepo();

        HotelService hotelService = new HotelService(roomRepo, guestRepo, bookingRepo);

        HotelCli cli = new HotelCli(hotelService);

        cli.start();
    }
}

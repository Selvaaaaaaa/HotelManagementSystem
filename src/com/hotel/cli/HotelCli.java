package com.hotel.cli;

import java.util.Scanner;

import com.hotel.model.*;
import com.hotel.repo.*;
import com.hotel.service.*;

public class HotelCli {
    
    private Scanner scan = new Scanner(System.in);

    private HotelService hotelService;

    public HotelCli(HotelService hotelService){
        this.hotelService = hotelService;
    }

    int choice;

    public void start(){

        do{
            System.out.println("=========HotelManagementSystem===========");
            System.out.println("Choices : ");
            System.out.println("1. Add Guests");
            System.out.println("2. View All Guests");
            System.out.println("3. Add Rooms");
            System.out.println("4. View All Rooms");
            System.out.println("5. Book A Room");
            System.out.println("6. View All Booked Rooms");
            System.out.println("7. Cancel a Booked Room");
            System.out.println("0. Exit");

            System.out.println("Enter A Choice : ");
            choice = scan.nextInt();
            scan.nextLine();

            switch(choice){
                case 1:
                    AddGuest();
                    break;
                case 2:
                    viewAllGuest();
                    break;
                case 3:
                    addRooms();
                    break;
                case 4:
                    viewAllRooms();
                    break;
                case 5:
                    bookRoom();
                    break;
                case 6:
                    viewBookedRooms();
                    break;
                case 7:
                    cancelBookedRoom();
                    break;
                case 0:
                    System.out.println("Exiting goodbye....");
                    break;
                default:
                    System.out.println("Inavlid Input. Try Again");

            }

        }while(choice != 0);
    }

        

    public void AddGuest(){

        System.out.println("Enter Guest id : ");
        int id = scan.nextInt();
        scan.nextLine();

        System.out.println("Enter Guest Name : ");
        String name = scan.nextLine();

        Guest guest = new Guest(id, name);

        boolean added = hotelService.registerGuest(guest);

        if(added){
            System.out.println("Guest Successfully Added!");

        }
        else{
            System.out.println("Guest Added failed");
        }

    }

    public void viewAllGuest(){

        if (hotelService.viewGuests().isEmpty()) {
            System.out.println("No guests found.");
            return;
        }

        for (Guest guest : hotelService.viewGuests()){

            System.out.println(guest.getGuestid() + " | " + guest.getName());
        }

    } 

    public void addRooms(){

        System.out.println("Enter Room Number : ");
        int number = scan.nextInt();
        scan.nextLine();

        System.out.println("Enter Room Type (Normal, Dulex, Ultra Dulex) : ");
        String type = scan.nextLine();

        System.out.println("Enter Room Price : ");
        double price = scan.nextDouble();
        
        Room room = new Room(number, type, price);

        boolean added = hotelService.addRoom(room);

        if(added){
            System.out.println("Room Added Successfully!");
        }
        else{
            System.out.println("Room Added Failed");
        }
    }

    public void viewAllRooms(){

        if (hotelService.viewRooms().isEmpty()) {
            System.out.println("No rooms found.");
            return;
        }

        for (Room room : hotelService.viewRooms()) {

            System.out.println("Room: " + room.getRoomNumber());
            System.out.println("Type: " + room.getType());
            System.out.println("Price: " + room.getPrice());
            System.out.println("Available: " + room.isAvailable());

            System.out.println("--------------------");
        }
    }

    public void bookRoom(){
        System.out.println("Enter Guest Id : ");
        int id = scan.nextInt();

        System.out.println("Enter Room Number : ");
        int number = scan.nextInt();

        boolean added = hotelService.bookRoom(id, number);

        if(added){
            System.out.println("Booking Successfull!");

        }
        else{
            System.out.println("Booking failed");
        }
    }

    public void viewBookedRooms(){
        if (hotelService.viewBookedRooms().isEmpty()) {
            System.out.println("No Booked rooms found.");
            return;
        }

        for(Booking booking : hotelService.viewBookedRooms()){
            System.out.println("Booking id : " + booking.getBookingid());
            System.out.println("Guest : " + booking.getGuest().getGuestid() + " | " + booking.getGuest().getName());
            System.out.println("Room : " + booking.getRoom().getRoomNumber() + " | " + booking.getRoom().getType() + " | " + booking.getRoom().getPrice());
        }
    }

    public void cancelBookedRoom(){
        System.out.println("Enter The Booking Id : ");
        int id = scan.nextInt();
        scan.nextLine();

        boolean removed = hotelService.cancelBooking(id);

        if(removed){
            System.out.println("Booking is Canceled");
        }
        else{
            System.out.println("Booking cancel is Failed");
        }
    }
}

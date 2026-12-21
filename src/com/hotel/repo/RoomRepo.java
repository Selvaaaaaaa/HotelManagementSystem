package com.hotel.repo;

import java.util.ArrayList;
import com.hotel.model.Room;

public class RoomRepo {
    private ArrayList<Room> rooms = new ArrayList<>();

    public void add(Room room){
        rooms.add(room);
    } 

    public Room findByid(int id){
        for(Room room : rooms){
            if(room.getRoomNumber() == id){
                return room;
            }
        }

        return null;
    }

    public ArrayList<Room> findAll(){
        return rooms;
    }
}

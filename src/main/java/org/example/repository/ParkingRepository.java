package org.example.repository;

import org.example.entity.Parking;
import org.example.entity.ParkingDetails;
import org.example.enums.ParkingStatus;

import java.util.HashMap;

public class ParkingRepository {
    //aways take a concurrence hashmap
    //try to implement constemp
    //
    public static HashMap<String, Parking> parkingTable = new HashMap<>(); // break this hashmap
    public static HashMap<String, ParkingDetails> parkingDetailsTable = new HashMap<>();
    public void updatParkingStatus(String parkingId, ParkingStatus status){
        parkingTable.get(parkingId).setStatus(status);
    }
}

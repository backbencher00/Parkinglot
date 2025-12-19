package org.example.repository;

import org.example.entity.ParkingDetails;
import org.example.entity.Ticket;
import org.example.entity.VehicleDetail;

import java.util.HashMap;

public class TicketRepository {
    public static HashMap<String, Ticket> ticketTable = new HashMap<>();
    public boolean saveTicket(String ticketId, Long entryTime, ParkingDetails parkingDetails, VehicleDetail vehicleDetail) {
        Ticket ticket = Ticket.builder()
                .ticketId(ticketId)
                .parkingDetails(parkingDetails)
                .entryTimeStamp(entryTime)
                .vehicleDetail(vehicleDetail)
                .build();
        ticketTable.put(ticketId, ticket);
        return true;
    }
}

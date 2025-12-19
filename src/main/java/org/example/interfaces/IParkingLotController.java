package org.example.interfaces;

import org.example.request.ParkingTicketRequest;
import org.example.response.ParkingRecieptResponse;
import org.example.response.ParkingTicketResponse;

public interface IParkingLotController{
    public ParkingTicketResponse generateParkingTicket(ParkingTicketRequest request);
    public ParkingRecieptResponse generateParkingReciept(String recieptNumber);
}

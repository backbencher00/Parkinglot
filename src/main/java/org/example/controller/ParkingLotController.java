package org.example.controller;

import org.example.interfaces.IParkingLotController;
import org.example.request.ParkingTicketRequest;
import org.example.response.ParkingRecieptResponse;
import org.example.response.ParkingTicketResponse;
import org.example.service.RecieptService;
import org.example.service.TicketService;

public class ParkingLotController implements IParkingLotController {
    public static TicketService ticketService = new TicketService();
    public static RecieptService recieptService = new RecieptService();
    @Override
    public ParkingTicketResponse generateParkingTicket(ParkingTicketRequest request) {
        return ticketService.generateParkingTicket(request);
    }

    @Override
    public ParkingRecieptResponse generateParkingReciept(String recieptNumber) {
        return recieptService.generateReciept(recieptNumber);
    }
}

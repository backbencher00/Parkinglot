package org.example;

import org.example.controller.ParkingLotController;
import org.example.entity.Gate;
import org.example.entity.Parking;
import org.example.entity.ParkingDetails;
import org.example.entity.ParkingLot;
import org.example.enums.*;
import org.example.repository.GateRepository;
import org.example.repository.ParkingLotRepository;
import org.example.repository.ParkingRepository;
import org.example.request.ParkingTicketRequest;
import org.example.response.ParkingRecieptResponse;
import org.example.response.ParkingTicketResponse;

import java.util.Arrays;


public class Main {
    public static void main(String[] args) {

        System.out.println("Hello, World!");
        updateParkginLot();
        ParkingLotController controller = new ParkingLotController();
        ParkingTicketResponse response = controller.generateParkingTicket(ParkingTicketRequest
                .builder()
                        .gateNumber("g1")
                        .operatorId("op1")
                        .vehicleNumber("KA123")
                        .vehicleType(VehicleType.FOUR_WHEELER)
                .build());

        System.out.println(response.getTicketId());
        System.out.println(response.getEntryTime());
        System.out.println(response.getParkginDetails().getParkingDetailsId());
        System.out.println(response.getParkginDetails().getLevel().toString());
        System.out.println(response.getParkginDetails().getZone().toString());
        System.out.println(response.getParkginDetails().getParkingNumber().toString());

        System.out.println(response.getType());

        System.out.println("*************************************************************");
        ParkingRecieptResponse parkingRecieptResponse = controller.generateParkingReciept(response.getTicketId());
        System.out.println(parkingRecieptResponse.getRecieptId());
        System.out.println(parkingRecieptResponse.getEntryTime());
        System.out.println(parkingRecieptResponse.getParkingDetails());
        System.out.println(parkingRecieptResponse.getParkingDetails().getLevel().toString());
        System.out.println(parkingRecieptResponse.getParkingDetails().getZone().toString());
        System.out.println(parkingRecieptResponse.getParkingDetails().getParkingNumber().toString());


    }

    public static void updateParkginLot(){
        buildGateDb();
        buildParkingDetailsDb();
        buildParkingDB();
        buildParkingLotDB();
    }

    private static void buildParkingLotDB() {
        ParkingLot pl1 = ParkingLot
                .builder()
                .parkingLotId("pl1")
                .gates(
                    Arrays.asList("g1", "g2", "g3"))
                .parkings(Arrays.asList("p1", "p2"))
                .build();
        ParkingLotRepository.parkingLotTable.put("pl1", pl1);
    }

    private static void buildParkingDB() {
        Parking p1 = Parking
                .builder()
                .parkingId("p1")
                .parkingDetailsId("pd1")
                .status(ParkingStatus.AVAILABLE)
                .type(ParkingType.FOUR_WHEELER)
                .build();

        Parking p2 = Parking
                .builder()
                .parkingId("p2")
                .parkingDetailsId("pd2")
                .status(ParkingStatus.AVAILABLE)
                .type(ParkingType.TWO_WHEELER)
                .build();
        ParkingRepository.parkingTable.put("p1", p1);
        ParkingRepository.parkingTable.put("p2", p2);
    }

    private static void buildParkingDetailsDb() {
        ParkingDetails pd1 = ParkingDetails
                .builder()
                .level(ParkingLevel.FIRST)
                .zone(ParkingZone.BLUE)
                .parkingDetailsId("pd1")
                .parkingNumber(1)
                .build();

        ParkingDetails pd2 = ParkingDetails
                .builder()
                .level(ParkingLevel.SECOND)
                .zone(ParkingZone.YELLOW)
                .parkingDetailsId("pd2")
                .parkingNumber(1)
                .build();

        ParkingRepository.parkingDetailsTable.put("pd1", pd1);

        ParkingRepository.parkingDetailsTable.put("pd2", pd2);
    }

    private static void buildGateDb() {
        Gate gate1 = Gate.builder()
                .gateId("G1")
                .status(GateStatus.OPEN)
                .type(GateType.ENTRY)
                .build();
        Gate gate2 = Gate.builder()
                .gateId("G1")
                .status(GateStatus.OPEN)
                .type(GateType.ENTRY)
                .build();
        Gate gate3 = Gate.builder()
                .gateId("G1")
                .status(GateStatus.OPEN)
                .type(GateType.ENTRY)
                .build();
        GateRepository.gateTable.put("g1", gate1);
        GateRepository.gateTable.put("g2", gate2);
        GateRepository.gateTable.put("g3", gate3);
    }


}
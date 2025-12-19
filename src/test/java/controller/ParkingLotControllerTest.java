package controller;

import org.example.entity.Parking;
import org.example.enums.ParkingStatus;
import org.example.enums.VehicleType;
import org.example.repository.ParkingRepository;
import org.example.request.ParkingTicketRequest;
import org.example.response.ParkingTicketResponse;
import org.example.service.TicketService;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.example.Main.updateParkginLot;

public class ParkingLotControllerTest {
    TicketService ticketService = new TicketService();

    @Before
    public void initBefore(){
        updateParkginLot();
    }

    @After
    public void initAfter(){
        updateParkginLot();
    }

    @Test
    public void generateParkingTicketTestPass() {
        ParkingTicketRequest request = ParkingTicketRequest
                .builder()
                .gateNumber("g1")
                .operatorId("op1")
                .vehicleNumber("KA123")
                .vehicleType(VehicleType.FOUR_WHEELER)
                .build();
        ParkingTicketResponse response = ticketService.generateParkingTicket(request);
        Assert.assertEquals(VehicleType.FOUR_WHEELER.toString(), response.getType().toString());
    }

    @Test
    public void generateParkingTicketTestFailed() {
        ParkingTicketRequest request = ParkingTicketRequest
                .builder()
                .gateNumber("g1")
                .operatorId("op1")
                .vehicleNumber("KA123")
                .vehicleType(VehicleType.FOUR_WHEELER)
                .build();
        ParkingTicketResponse response = ticketService.generateParkingTicket(request);
        Assert.assertNotEquals(VehicleType.TWO_WHEELER.toString(), response.getType().toString());
    }

    @Test
    public void generateParkingTicketTestTwoWheeler() {
        ParkingTicketRequest request = ParkingTicketRequest
                .builder()
                .gateNumber("g1")
                .operatorId("op1")
                .vehicleNumber("KA123")
                .vehicleType(VehicleType.TWO_WHEELER)
                .build();
        ParkingTicketResponse response = ticketService.generateParkingTicket(request);
        Assert.assertEquals(VehicleType.TWO_WHEELER.toString(), response.getType().toString());
    }

    @Test(expected = RuntimeException.class)
    public void generateParkingTicketTestFailedWhenInvalidVehicleType() {
        ParkingTicketRequest request = ParkingTicketRequest
                .builder()
                .gateNumber("g1")
                .operatorId("op1")
                .vehicleNumber("KA123")
                .vehicleType(null)
                .build();
        ticketService.generateParkingTicket(request);
    }

    @Test
    public void generateParkingTicketWhenParkingIsNotAvailable() {
        Parking parking= ParkingRepository.parkingTable.get("p1");
        parking.setStatus(ParkingStatus.OCCUPIED);
        ParkingTicketRequest request = ParkingTicketRequest
                .builder()
                .gateNumber("g1")
                .operatorId("op1")
                .vehicleNumber("KA123")
                .vehicleType(VehicleType.FOUR_WHEELER)
                .build();

        try {
            ticketService.generateParkingTicket(request);
            Assert.fail("Expected RuntimeException to be thrown");
        } catch (RuntimeException e) {
            Assert.assertEquals("Parking is not Available for : FOUR_WHEELER", e.getMessage());
        }
    }
}

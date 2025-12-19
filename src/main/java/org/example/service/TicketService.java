package org.example.service;

import org.example.entity.Parking;
import org.example.entity.ParkingDetails;
import org.example.entity.VehicleDetail;
import org.example.enums.ParkingStatus;
import org.example.enums.ParkingType;
import org.example.enums.VehicleType;
import org.example.repository.ParkingRepository;
import org.example.repository.TicketRepository;
import org.example.request.ParkingTicketRequest;
import org.example.response.ParkingTicketResponse;

import java.util.HashMap;
import java.util.Map;

public class TicketService {
    TicketRepository ticketRepository = new TicketRepository();
    ParkingRepository parkingRepository = new ParkingRepository();

    public ParkingTicketResponse generateParkingTicket(ParkingTicketRequest request) {
        String ticketId = buildTicketUUID(request.getVehicleType(), request.getVehicleNumber());
        ParkingType parkingType = getParkingTypeOfRespectedVehicleType(request.getVehicleType());
        Parking parking = getAvailableParkingDetails(parkingType);
        if (parking == null) {
            throw new RuntimeException("Parking is not Available for : " + request.getVehicleType());
        }
        ParkingDetails parkingDetails = ParkingRepository.parkingDetailsTable.get(parking.getParkingDetailsId());
        Long entryTImeInMillis = System.currentTimeMillis();
        String entryTime = String.valueOf(entryTImeInMillis);
        ticketRepository.saveTicket(ticketId, entryTImeInMillis, parkingDetails, VehicleDetail.builder()
                .vehicleId(request.getVehicleNumber())
                .vehicleRegistrationNumber(request.getVehicleNumber())
                .type(request.getVehicleType())
                        .
                build());
        parkingRepository.updatParkingStatus(parking.getParkingId(), ParkingStatus.OCCUPIED);
        return ParkingTicketResponse
                .builder()
                .ticketId(ticketId)
                .parkginDetails(parkingDetails)
                .type(parkingType)
                .entryTime(entryTime)
                .build();
    }

    private String buildTicketUUID(VehicleType type, String vehicleNumber) {
        return String.valueOf(System.currentTimeMillis()) + type + vehicleNumber;
    }

    private Parking getAvailableParkingDetails(ParkingType type) {
        HashMap<String, Parking> parkings = ParkingRepository.parkingTable;
        for (Map.Entry<String, Parking> parking : parkings.entrySet()) {
            Parking currParking = parking.getValue();
            if (ParkingStatus.AVAILABLE.equals(currParking.getStatus()) && currParking.getType().equals(type)) {
                return currParking;
            }
        }
        return null;
    }

    private ParkingType getParkingTypeOfRespectedVehicleType(VehicleType vehicleType) {
        if (VehicleType.FOUR_WHEELER.equals(vehicleType)) {
            return ParkingType.FOUR_WHEELER;
        } else if (VehicleType.TWO_WHEELER.equals(vehicleType)) {
            return ParkingType.TWO_WHEELER;
        } else {
            throw new RuntimeException("Invalid Vehicle Type");
        }
    }
}

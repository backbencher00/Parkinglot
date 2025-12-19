package org.example.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.VehicleType;

@Getter
@Setter
@Builder
public class ParkingTicketRequest {
    private String vehicleNumber;
    private VehicleType vehicleType;
    private String operatorId;
    private String gateNumber;
}

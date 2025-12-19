package org.example.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.entity.ParkingDetails;
import org.example.enums.VehicleType;
@Builder
@Setter
@Getter
public class ParkingRecieptResponse {
    private String recieptId;
    private VehicleType vehicleType;
    private String carRegistrationNumber;
    private ParkingDetails parkingDetails;
    private Long entryTime;
    private Long exitTime;
    private Integer totalHours;
    private Double parkingCharges;
}

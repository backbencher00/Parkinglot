package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.PaymentMode;
import org.example.enums.PaymentStatus;
import org.example.enums.VehicleType;

@Builder
@Setter
@Getter
public class Reciept {
    private String recieptId;
    private String vehicleRegistrationNumber;
    private VehicleType vehicleType;
    private ParkingDetails parkingDetails;
    private Long parkingEntryTime;
    private Long parkingExitTime;
    private Double parkingCharges;
    private Integer totalHourCarParked;
    private String operatorIdForPayment;
    private Payment paymentDetails;
}

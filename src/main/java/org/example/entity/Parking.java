package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.ParkingStatus;
import org.example.enums.ParkingType;
@Getter
@Setter
@Builder
public class Parking {
    private String parkingId;
    private ParkingType type;
    private ParkingStatus status;
    private String parkingDetailsId;
}

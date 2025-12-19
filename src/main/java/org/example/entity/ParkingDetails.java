package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.ParkingLevel;
import org.example.enums.ParkingZone;
@Getter
@Setter
@Builder
public class ParkingDetails {
    private String parkingDetailsId;
    private Integer parkingNumber;
    private ParkingLevel level;
    private ParkingZone zone;
}

package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.VehicleType;

@Getter
@Setter
@Builder
public class VehicleDetail {
    private String vehicleId;
    private String vehicleRegistrationNumber;
    private VehicleType type;
}

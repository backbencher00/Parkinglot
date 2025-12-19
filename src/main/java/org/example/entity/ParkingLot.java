package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Builder
public class ParkingLot {
    private String parkingLotId;
    private List<String> gates;
    private List<String> parkings;
}

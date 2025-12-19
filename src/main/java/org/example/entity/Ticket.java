package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class Ticket {
   private String ticketId;
   private ParkingDetails parkingDetails;
   private Long entryTimeStamp;
   private VehicleDetail vehicleDetail;
}

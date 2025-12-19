package org.example.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.entity.ParkingDetails;
import org.example.enums.ParkingType;

@Builder
@Setter
@Getter
@ToString
public class ParkingTicketResponse {
    private String ticketId;
    private String entryTime;
    private ParkingType type;
    private ParkingDetails parkginDetails;
}

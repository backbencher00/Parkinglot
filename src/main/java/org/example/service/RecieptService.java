package org.example.service;

import org.example.entity.Payment;
import org.example.entity.Reciept;
import org.example.entity.Ticket;
import org.example.enums.PaymentMode;
import org.example.enums.PaymentStatus;
import org.example.enums.VehicleType;
import org.example.repository.RecieptRepository;
import org.example.repository.TicketRepository;
import org.example.response.ParkingRecieptResponse;

import java.util.UUID;

public class RecieptService{
    public ParkingRecieptResponse generateReciept(String recieptId){
        Ticket ticket = TicketRepository.ticketTable.get(recieptId);
        Long exitTime = System.currentTimeMillis();
        Integer totalTimeInHour = calculateTotalHours(ticket.getEntryTimeStamp(), exitTime);
        Double parkingCharges = calculateParkingCharges(ticket.getVehicleDetail().getType(), totalTimeInHour);
        Payment paymentDetails = Payment
                .builder()
                .paymentMode(PaymentMode.UPI)
                .paymentStatus(PaymentStatus.SUCCEED)
                .txnId(UUID.randomUUID().toString())
                .txnAmount(parkingCharges)
                .build();
        RecieptRepository.paymentTable.put(UUID.randomUUID().toString(), paymentDetails);
        Reciept reciept = Reciept
                .builder()
                .recieptId(recieptId)
                .parkingDetails(ticket.getParkingDetails())
                .vehicleRegistrationNumber(ticket.getVehicleDetail().getVehicleRegistrationNumber())
                .vehicleType(ticket.getVehicleDetail().getType())
                .parkingEntryTime(ticket.getEntryTimeStamp())
                .parkingExitTime(exitTime)
                .totalHourCarParked(totalTimeInHour)
                .parkingCharges(parkingCharges)
                .paymentDetails(paymentDetails)
                .build();
        RecieptRepository.recieptTable.put(recieptId, reciept);

        return ParkingRecieptResponse
                .builder()
                .recieptId(ticket.getTicketId())
                .vehicleType(ticket.getVehicleDetail().getType())
                .carRegistrationNumber(ticket.getVehicleDetail().getVehicleRegistrationNumber())
                .parkingDetails(ticket.getParkingDetails())
                .entryTime(ticket.getEntryTimeStamp())
                .exitTime(exitTime)
                .totalHours(totalTimeInHour)
                .parkingCharges(parkingCharges)
                .build();
    }

    private int calculateTotalHours(Long entryTime, Long exitTime){
        long totalTimeInMillis = (exitTime - entryTime);
        long totalTimeInSec = totalTimeInMillis/1000;
        long totalTimeInHour = totalTimeInSec/(60*60);
        return Math.toIntExact(totalTimeInHour);

    }

    private Double calculateParkingCharges(VehicleType vehicleType, Integer timeInHours){
        if(VehicleType.TWO_WHEELER.equals(vehicleType)){
            return (timeInHours*50.00);
        }else if(VehicleType.FOUR_WHEELER.equals(vehicleType)){
            return (timeInHours*100.00);
        }else {
            throw new RuntimeException("Invalid Vehicle Type");
        }
    }
}

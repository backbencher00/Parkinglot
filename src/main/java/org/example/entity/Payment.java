package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.PaymentMode;
import org.example.enums.PaymentStatus;
@Getter
@Setter
@Builder
public class Payment {
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
    private String txnId;
    private Double txnAmount;
}

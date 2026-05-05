package com.example.paymentservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDTO {
    // Total amt to be deducted and not amt per unit
    private Long amount;
    private String orderId;
    private String phoneNumber;
    private String name;
    private String email;
}

package com.example.paymentservice.paymentgateways;

import org.springframework.stereotype.Component;

@Component
public class Stripe implements IPaymentGateway {
    @Override
    public String createPaymentGateway(Long amount, String orderId, String phoneNumber, String name, String email) {
        return "";
    }
}

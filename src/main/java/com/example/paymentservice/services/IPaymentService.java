package com.example.paymentservice.services;

import com.razorpay.RazorpayException;

public interface IPaymentService {
    String getPaymentLink( Long amount,
                           String orderId,
                           String phoneNumber,
                           String name,
                           String email) throws RazorpayException;
}

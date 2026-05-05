package com.example.paymentservice.paymentgateways;

import com.razorpay.RazorpayException;

public interface IPaymentGateway {
    String createPaymentGateway( Long amount,
                                 String orderId,
                                 String phoneNumber,
                                 String name,
                                 String email) throws RazorpayException;
}

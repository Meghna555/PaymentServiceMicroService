package com.example.paymentservice.paymentgateways;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatewayChooserStrategy {

    @Autowired
    private Razorpay razorpay;

    @Autowired
    private Stripe stripe;

    public IPaymentGateway getPaymentGatewayChooserStrategy(){
        /*
        Strategy pattern
        to be implemented
         */
        return razorpay;
    }

}

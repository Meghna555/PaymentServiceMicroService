package com.example.paymentservice.services;

import com.example.paymentservice.paymentgateways.IPaymentGateway;
import com.example.paymentservice.paymentgateways.PaymentGatewayChooserStrategy;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService {

    @Autowired
    private PaymentGatewayChooserStrategy paymentGatewayChooserStrategy;

    @Override
    public String getPaymentLink(Long amount,
                                 String orderId,
                                 String phoneNumber,
                                 String name,
                                 String email) throws RazorpayException {
        /*
        1) Get the strategy
        2) Call the strategy to get
         */
        IPaymentGateway paymentGateway = paymentGatewayChooserStrategy.getPaymentGatewayChooserStrategy();
        return paymentGateway.createPaymentGateway(
                amount,
                orderId,
                phoneNumber,
                name,
                email);

    }
}

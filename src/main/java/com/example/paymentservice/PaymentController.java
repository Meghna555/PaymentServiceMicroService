package com.example.paymentservice;

import com.example.paymentservice.dtos.PaymentRequestDTO;
import com.example.paymentservice.services.IPaymentService;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private IPaymentService paymentService;

    /*
    API for generatePaymentLink
    Type : POST
    Request : DTO
        -PaymentRequestDTO
    Response : DTO
        -PaymentResponseDTO
     */
    @PostMapping
    public String generatePaymentLink(@RequestBody PaymentRequestDTO paymentRequestDTO) throws RazorpayException {
        return paymentService.getPaymentLink(paymentRequestDTO.getAmount(),
                paymentRequestDTO.getOrderId(),
                paymentRequestDTO.getPhoneNumber(),
                paymentRequestDTO.getName(),
                paymentRequestDTO.getEmail());
    }
}

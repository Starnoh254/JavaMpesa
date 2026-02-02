package com.starnoh.mpesaIntegration.controller;

import com.starnoh.mpesaIntegration.dto.MpesaRequestDTO;
import com.starnoh.mpesaIntegration.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;


    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/mpesa")
    public ResponseEntity<?> initiatePayment(
            @RequestBody MpesaRequestDTO request
    ){
        return ResponseEntity.ok(
                paymentService.initializeMpesaPayment(request)
        );
    }
}

package com.starnoh.mpesaIntegration.service;

import com.starnoh.mpesaIntegration.dto.MpesaRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String initializeMpesaPayment(MpesaRequestDTO request){

        // 1. Validate business rules
        // 2. Call Mpesa API
        // 3. Save transaction
        // 4. Return response

        return "Payment initiated";
    }

}

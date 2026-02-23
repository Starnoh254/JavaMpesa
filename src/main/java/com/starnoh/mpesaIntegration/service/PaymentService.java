package com.starnoh.mpesaIntegration.service;

import com.starnoh.mpesaIntegration.dto.MpesaRequestDTO;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;


@Service
public class PaymentService {

    private final MpesaAuthService mpesaAuthService;

    public PaymentService(MpesaAuthService mpesaAuthService) {
        this.mpesaAuthService = mpesaAuthService;
    }

    public String initializeMpesaPayment(MpesaRequestDTO request){





        // 1. Validate business rules
        // 2. Call Mpesa API
        // 3. Save transaction
        // 4. Return response

        RestTemplate restTemplate = new RestTemplate();

        try {


            String accessToken = mpesaAuthService.getAccessToken();

            System.out.println("here is the Access token: " + accessToken);

            String url = "https://sandbox.safaricom.co.ke/mpesa/stkpush/v1/processrequest";

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = new HashMap<>();

            String shortCode = "174379";
            String passkey = "bfb279f9aa9bdbcf158e97dd71a467cd2e0c893059b10f78e6b72ada1ed2c919";
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
            String dataToEncode = shortCode + passkey + timestamp;

            String password = Base64.getEncoder().encodeToString(dataToEncode.getBytes());

            body.put("BusinessShortCode", shortCode);
            body.put("Password", password);
            body.put("Timestamp", timestamp);
            body.put("TransactionType", "CustomerPayBillOnline");
            body.put("Amount", request.getAmount().intValue());
            body.put("PartyA", request.getPhoneNumber());
            body.put("PartyB", "174379");
            body.put("PhoneNumber", request.getPhoneNumber());
            body.put("CallBackURL", "https://yourdomain.com/callback");
            body.put("AccountReference", "Test");
            body.put("TransactionDesc", "Payment");

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(body, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, entity, String.class);

            return response.getBody();

        }

        catch (Exception e) {

            System.out.println("ERROR OCCURRED");
            e.printStackTrace();
            return "Failed to initiate payment: " + e.getMessage();
        }


    }

}

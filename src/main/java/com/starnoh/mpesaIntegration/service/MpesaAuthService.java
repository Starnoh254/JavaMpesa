package com.starnoh.mpesaIntegration.service;


import com.starnoh.mpesaIntegration.config.MpesaConfig;
import org.springframework.stereotype.Service;
import okhttp3.*;

import java.io.IOException;
import java.time.Instant;
import java.util.Base64;

@Service
public class MpesaAuthService {

    private final MpesaConfig mpesaConfig;

    public MpesaAuthService(MpesaConfig mpesaConfig){
        this.mpesaConfig = mpesaConfig;
    }

    private String accessToken;
    private Instant expiryTime;

    public String getAccessToken() {
        if (accessToken == null || Instant.now().isAfter(expiryTime)) {

            try {
                generateNewToken();
            }catch(IOException e) {
                throw new RuntimeException("Failed to generate M-pesa access token" , e);
            }

        }
        return accessToken;
    }

    private void generateNewToken() throws IOException {
        OkHttpClient client = new OkHttpClient();

        String consumerKey = mpesaConfig.getConsumerKey();
        String consumerSecret = mpesaConfig.getConsumerSecret();

        String credentials = consumerKey + ":" + consumerSecret;
        String encoded = Base64.getEncoder().encodeToString(credentials.getBytes());

        RequestBody body = RequestBody.create(new byte[0], null);

        Request request = new Request.Builder()
                .url("https://api.safaricom.co.ke/oauth/v1/generate?grant_type=client_credentials")
                .header("Authorization", "Basic " + encoded)
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        System.out.println(response.body().string());
    }
}

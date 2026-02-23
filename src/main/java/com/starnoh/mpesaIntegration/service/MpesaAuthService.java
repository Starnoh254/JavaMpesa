package com.starnoh.mpesaIntegration.service;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starnoh.mpesaIntegration.config.MpesaConfig;
import org.json.JSONException;
import org.json.JSONObject;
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
            }catch(IOException | JSONException e) {
                throw new RuntimeException("Failed to generate M-pesa access token" , e);
            }

        }
        return accessToken;
    }

    private void generateNewToken() throws IOException, JSONException {
        OkHttpClient client = new OkHttpClient();

        String consumerKey = mpesaConfig.getConsumerKey();
        String consumerSecret = mpesaConfig.getConsumerSecret();

        String credentials = consumerKey + ":" + consumerSecret;
        String encoded = Base64.getEncoder().encodeToString(credentials.getBytes());

        Request request = new Request.Builder()
                .url("https://sandbox.safaricom.co.ke/oauth/v1/generate?grant_type=client_credentials")
                .header("Authorization", "Basic " + encoded)
                .get()
                .build();

        Response response = client.newCall(request).execute();
        String json = response.body().string();
        System.out.println(response.code());
        System.out.println("Token response: " + json);

        JSONObject jsonObject = new JSONObject(json);
        accessToken = jsonObject.getString("access_token");
//        int expiresIn = jsonObject.getInt("expires_in");


    }
}

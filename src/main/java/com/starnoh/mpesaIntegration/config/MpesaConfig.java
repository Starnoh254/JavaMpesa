package com.starnoh.mpesaIntegration.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MpesaConfig {
    public String getConsumerSecret() {
        return consumerSecret;
    }

    public String getConsumerKey() {
        return consumerKey;
    }

    @Value("${mpesa.consumer.key}")
    private String consumerKey;

    @Value("${mpesa.consumer.secret}")
    private String consumerSecret;
}

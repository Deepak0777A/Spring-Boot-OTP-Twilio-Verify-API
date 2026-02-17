package com.example.SmsFristTry.config;



import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;



import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import com.twilio.Twilio;

@Configuration
public class TwilioConfig {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.api.key.sid}")
    private String apiKeySid;

    @Value("${twilio.api.key.secret}")
    private String apiKeySecret;

    @PostConstruct
    public void init() {
        Twilio.init(apiKeySid, apiKeySecret, accountSid);
    }
}


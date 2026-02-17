package com.example.SmsFristTry.service;

import com.twilio.rest.verify.v2.service.Verification;
import com.twilio.rest.verify.v2.service.VerificationCheck;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class VerifyService {

    @Value("${twilio.verify.service.sid}")
    private String verifyServiceSid;

    public String sendOtp(String phone) {

        Verification verification = Verification.creator(
                verifyServiceSid,
                phone,
                "sms"
        ).create();

        return verification.getStatus();
    }

    public String verifyOtp(String phone, String code) {

        VerificationCheck check = VerificationCheck.creator(verifyServiceSid)
                .setTo(phone)
                .setCode(code)
                .create();

        return check.getStatus();
    }
}

package com.example.SmsFristTry.controller;


import com.example.SmsFristTry.dto.SendOtpRequest;
import com.example.SmsFristTry.dto.VerifyOtpRequest;
import com.example.SmsFristTry.service.VerifyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/verify")
public class VerifyController {

    private final VerifyService verifyService;

    public VerifyController(VerifyService verifyService) {
        this.verifyService = verifyService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestBody SendOtpRequest request) {

        String status = verifyService.sendOtp(request.getPhone().trim());

        return ResponseEntity.ok("OTP sent. Status: " + status);
    }

    @PostMapping("/check")
    public ResponseEntity<String> checkOtp(@RequestBody VerifyOtpRequest request) {

        String status = verifyService.verifyOtp(
                request.getPhone().trim(),
                request.getCode().trim()
        );

        if ("approved".equalsIgnoreCase(status)) {
            return ResponseEntity.ok("OTP Verified Successfully");
        }

        return ResponseEntity.badRequest().body("Invalid or expired OTP");
    }
}

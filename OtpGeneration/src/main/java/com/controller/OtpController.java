package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.service.OtpService;

@RestController
@RequestMapping("/otp")
public class OtpController 
{
	@Autowired
    OtpService otpService;
	
	@PostMapping("/generate")
	public String generate(@RequestParam String phone) {
	    return otpService.generateOtp(phone);
	}
	@PostMapping("/verify")
    public String verify(@RequestParam String phone,
                         @RequestParam String otp) {

        boolean result = otpService.verifyOtp(phone, otp);

        return result ? "OTP Verified" : "Invalid OTP";

}
}

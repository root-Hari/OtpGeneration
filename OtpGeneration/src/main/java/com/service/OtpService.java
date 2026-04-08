package com.service;

import org.springframework.stereotype.Service;

@Service
public interface OtpService {

	String generateOtp(String phone);

	boolean verifyOtp(String phone, String otp);

}

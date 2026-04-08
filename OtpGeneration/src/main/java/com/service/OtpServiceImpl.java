package com.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.OtpEntity;
import com.repository.OtpRepository;
import com.util.OtpUtil;
import com.validator.OtpValidator;
import com.validator.PhoneValidator;
@Service
public class OtpServiceImpl implements OtpService
{
	@Autowired
	OtpRepository otpRepo;

	@Override
	public String generateOtp(String phone) 
	{
		PhoneValidator.validate(phone);
		checkRateLimit(phone);
	
	
	       String otp = OtpUtil.generateOtp();
	       OtpEntity entity=new OtpEntity();
	       entity.setPhone(phone);
	       entity.setOtp(otp);
	       entity.setCreatedAt(LocalDateTime.now());
	       entity.setExpTime(LocalDateTime.now().plusMinutes(5));
	       entity.setUsed(false);
	       otpRepo.save(entity);
		
		return otp;
	}
	

	@Override
	public boolean verifyOtp(String phone, String otp) {

        PhoneValidator.validate(phone);
        OtpValidator.validate(otp);

        OtpEntity entity = otpRepo
                .findTopByPhoneOrderByCreatedAtDesc(phone)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (entity.getUsed()) {
            throw new RuntimeException("OTP already used");
        }

        if (entity.getExpTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!entity.getOtp().equals(otp)) {
            return false;
        }

        entity.setUsed(true);
        otpRepo.save(entity);

        return true;
    }
	private void checkRateLimit(String phone) {

        List<OtpEntity> recent =
                otpRepo.findByPhoneAndCreatedAtAfter(
                        phone,
                        LocalDateTime.now().minusMinutes(10)
                );

        if (recent.size() >= 3) {
            throw new RuntimeException("Too many OTP requests. Try later.");
        }
    }


  
	
}




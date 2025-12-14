package com.ecommerce.kuchkitho.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.ecommerce.kuchkitho.model.LoginUser;
import com.ecommerce.kuchkitho.model.Otp;
import com.ecommerce.kuchkitho.response.CommonResponse;
import com.ecommerce.kuchkitho.security.OtpGenerationService;



@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class LoginController {
	    
    private OtpGenerationService otpService = OtpGenerationService.getInstance();

    @RequestMapping(value="/login", method = RequestMethod.POST)
    public ResponseEntity<?> loginUser(@RequestBody LoginUser user){
    	
    	int otpNumber= otpService.generateOTP(user.getUsername());
    	Otp otp= new Otp();
    	otp.setUsername(user.getUsername());
    	otp.setOtp(otpNumber);
    	otp.setOtp(otpNumber);
    	return ResponseEntity.ok(new CommonResponse("Successfully send otp",200));
    }
}

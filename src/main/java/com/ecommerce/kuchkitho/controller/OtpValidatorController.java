package com.ecommerce.kuchkitho.controller;


import com.ecommerce.kuchkitho.error.CommonError;
import com.ecommerce.kuchkitho.model.AuthToken;
import com.ecommerce.kuchkitho.model.LoginUser;
import com.ecommerce.kuchkitho.model.Otp;
import com.ecommerce.kuchkitho.model.Role;
import com.ecommerce.kuchkitho.security.OtpGenerationService;
import com.ecommerce.kuchkitho.security.TokenProvider;
import com.ecommerce.kuchkitho.service.UserService;

import java.util.ArrayList;
import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
public class OtpValidatorController {



    @Autowired
    private TokenProvider jwtTokenUtil;

    @Autowired
    private UserDetailsService userDetailsService;
    
    @Autowired
    private UserService userService;
    
    private OtpGenerationService otpService = OtpGenerationService.getInstance();

    @RequestMapping(value = "/user/otp/validate", method = RequestMethod.POST)
    public ResponseEntity<?> registerUser(@RequestBody Otp otp) throws AuthenticationException {
    	
        if (otp.getOtp()==otpService.getOtp(otp.getUsername())) {
        	
        	LoginUser user = new LoginUser();
        	user.setUsername(otp.getUsername());
        	userService.save(user,getRoles("USER"));
   
        	return ResponseEntity.ok(new AuthToken(getToken(otp.getUsername())));
        }
       
 	   	return ResponseEntity.ok(inValidOTPErr());
    }
    
    @RequestMapping(value = "/admin/otp/validate", method = RequestMethod.POST)
    public ResponseEntity<?> registerAdmin(@RequestBody Otp otp) throws AuthenticationException {
    	
        if (otp.getOtp()==otpService.getOtp(otp.getUsername())) {
        	
        	LoginUser user = new LoginUser();
        	user.setUsername(otp.getUsername());
        	userService.save(user,getRoles("ADMIN"));
        	
        	return ResponseEntity.ok(new AuthToken(getToken(otp.getUsername())));
        }
       
 	   	return ResponseEntity.ok(inValidOTPErr());
    }
    
    @RequestMapping(value = "/seller/otp/validate", method = RequestMethod.POST)
    public ResponseEntity<?> registerSeller(@RequestBody Otp otp) throws AuthenticationException {
    	
        if (otp.getOtp()==otpService.getOtp(otp.getUsername())) {
        	
        	LoginUser user = new LoginUser();
        	user.setUsername(otp.getUsername());
        	userService.save(user,getRoles("SELLER"));
        	
        	return ResponseEntity.ok(new AuthToken(getToken(otp.getUsername())));
        }
       
 	   	return ResponseEntity.ok(inValidOTPErr());
    }
    
    
    private String getToken(String username) {
  		
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
              
        final Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());
        final String token = jwtTokenUtil.generateToken(authentication);
        return token;
    }

    private HashSet<Role> getRoles(String usr){
    	
    	HashSet<Role> roleSet = new HashSet<>();
     	ArrayList<String> roleList= new ArrayList<>();
     	
     	if (usr=="ADMIN") {
     		roleList.add("ADMIN");
     		roleList.add("SELLER");
     		roleList.add("USER");
     	}
     	else if (usr=="SELLER") {
     		roleList.add("SELLER");
     		roleList.add("USER");
     	}
     	else {
     		roleList.add("USER");
     	}
     	
    	for (String name:roleList) {
    		Role role= new Role();
    		role.setName(name);
    		roleSet.add(role);
    	}
    	return roleSet;
    }
  
    private CommonError inValidOTPErr() {
    	
    	CommonError cr = new CommonError();
 	   	cr.setMessage("Please enter the valid otp");
 	   	cr.setScode(400);
 	   	return cr;
	}

}

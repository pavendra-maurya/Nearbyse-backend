package com.ecommerce.kuchkitho.security;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

import static com.ecommerce.kuchkitho.constant.Constants.OTP_LEN;
import static com.ecommerce.kuchkitho.constant.Constants.OTP_EXPIRED_SEC;
import static com.ecommerce.kuchkitho.constant.Constants.ACCOUNT_SID;
import static com.ecommerce.kuchkitho.constant.Constants.AUTH_TOKEN;
import static com.ecommerce.kuchkitho.constant.Constants.REGISTER_PHONE_NUMBER;;


public class OtpGenerationService {
	
	 private LoadingCache<String, Integer> otpCache;
	 
	 private static OtpGenerationService instance;
	 static final Object lock = new Object();
	 
	 private OtpGenerationService(){
		 super();
		 	otpCache = CacheBuilder.newBuilder().
		     expireAfterWrite(OTP_EXPIRED_SEC, TimeUnit.SECONDS).build(new CacheLoader<String, Integer>() {
		      public Integer load(String key) {
		             return 0;
		       }
		   });
		 }
	 
	  public static OtpGenerationService getInstance() {
		
		  synchronized (lock) {
			  if (instance==null) {
				  instance= new OtpGenerationService();
				  return instance;
			  }
			  return instance;
		  }
	  }
	
		public int generateOTP(String username) {
			    String numbers = "0123456789"; 
			    int len= OTP_LEN;
		        Random rndm_method = new Random(); 
		  
		        char[] otp = new char[len]; 
		  
		        for (int i = 0; i < len; i++) 
		        { 
		            otp[i] = numbers.charAt(rndm_method.nextInt(numbers.length())); 
		        } 
		        
		       int res =  Integer.parseInt(new String(otp));
		       
		        otpCache.put(username, res);
		        otpSender(username, res);
		        return res;
		}


	   public int getOtp(String key){ 
				try{
					return otpCache.get(key); 
				}catch (Exception e){
					return 0; 
			}
	   }
			
		public void clearOTP(String key){ 
				otpCache.invalidate(key);
		 }
		
		private  void otpSender(String PhoneNumber, int otp) {
			   
				String PhoneNum = PhoneNumber;
						
				if(!PhoneNumber.startsWith("+91")) {
					PhoneNum="+91"+PhoneNum;
				}
			
			   Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
		        Message message = Message.creator(
		                new com.twilio.type.PhoneNumber(PhoneNum),
		                new com.twilio.type.PhoneNumber(REGISTER_PHONE_NUMBER),
		                "Otp to login in kuchkitho "+ otp
		          )
		       .create();
		        
		        
		}
			

}

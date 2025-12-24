package com.pulseInsight.controller;


import com.pulseInsight.config.NotSecure;
import com.pulseInsight.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class JwtController {

    @Autowired
    private JwtService jwtService;


    @GetMapping("/geneOtp/{mobileNumber}/{email}")
    @NotSecure
    public String generateLoginOtp(@PathVariable(name = "mobileNumber") String mobileNumber, @PathVariable(name = "email") String email){
        jwtService.generateLoginOtp(mobileNumber,email);
        return "OTP generated Successfully";
    }


    @GetMapping("/authOtp/{mobileNumber}/{email}/{otp}")
    @NotSecure
    public ResponseEntity<?> authOtp(HttpServletRequest request,
                                     @PathVariable(name = "mobileNumber") String mobileNumber,
                                     @PathVariable(name = "otp") String otp, @PathVariable(name = "email") String email){

      String ipAddress=  request.getRemoteAddr ();
       return ResponseEntity.ok(jwtService.generateJwtToken(mobileNumber,otp,email,ipAddress));
//        JwtToken jwtToken=jwtService.generateJwtToken(mobileNumber,otp);
//        return ResponseEntity.ok (new CustomResponse<> (true,jwtToken));
    }
}

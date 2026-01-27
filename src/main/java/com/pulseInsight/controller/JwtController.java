package com.pulseInsight.controller;


import com.pulseInsight.config.NotSecure;
import com.pulseInsight.dto.requestModel.OtpRequestDto;
import com.pulseInsight.service.JwtService;
import com.pulseInsight.vo.PulseResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api")
@CrossOrigin(
        origins = "http://localhost:3000",
        allowCredentials = "true"
)
public class JwtController {

    @Autowired
    private JwtService jwtService;


    @PostMapping("/genOTP")
    @NotSecure
    public ResponseEntity<PulseResponseDto> generateLoginOtp(@RequestBody OtpRequestDto otpRequestDto) throws IOException, InterruptedException {
        jwtService.generateLoginOtp(otpRequestDto);
        return PulseResponseDto.success();
    }


    @GetMapping("/authOtp/{mobileNumber}/{email}/{otp}")
    @NotSecure
    public ResponseEntity<?> authOtp(HttpServletRequest request,
                                     @PathVariable(name = "mobileNumber") String mobileNumber,
                                     @PathVariable(name = "otp") String otp,
                                     @PathVariable(name = "email") String email){

      String ipAddress=  request.getRemoteAddr ();
       return PulseResponseDto.success(jwtService.generateJwtToken(mobileNumber,otp,email,ipAddress));
//        JwtToken jwtToken=jwtService.generateJwtToken(mobileNumber,otp);
//        return ResponseEntity.ok (new CustomResponse<> (true,jwtToken));
    }
}

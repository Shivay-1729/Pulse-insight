package com.pulseInsight.service;

import com.pi.nsight.dto.responseModel.JwtToken;

public interface JwtService {

    void generateLoginOtp(String mobileNumber,String email);

    JwtToken generateJwtToken(String mobileNumber,String otp,String email,String ipAddress);

}

package com.pulseInsight.service;

import com.pulseInsight.dto.requestModel.OtpRequestDto;
import com.pulseInsight.dto.responseModel.JwtToken;

import java.io.IOException;

public interface JwtService {

    void generateLoginOtp(OtpRequestDto otpRequestDto) throws IOException, InterruptedException;

    JwtToken generateJwtToken(String mobileNumber, String otp, String email, String ipAddress);

}

package com.pulseInsight.service;

import java.io.IOException;

public interface SmsService {
    void sendOtp(String mobileNo,String otp) throws IOException, InterruptedException;
}

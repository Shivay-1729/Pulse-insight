package com.pulseInsight.service.impl;


import com.pulseInsight.config.JwtUtil;
import com.pulseInsight.dto.requestModel.OtpRequestDto;
import com.pulseInsight.dto.responseModel.JwtToken;
import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.entity.UserOtpEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightCustomerException;
import com.pulseInsight.exception.pulseexceptions.PulseInsightMobileNoExceptions;
import com.pulseInsight.exception.pulseexceptions.PulseInsightOtpNotFoundException;
import com.pulseInsight.repository.CustomerRepository;
import com.pulseInsight.repository.OtpRepository;
import com.pulseInsight.service.CustomerService;
import com.pulseInsight.service.EmailService;
import com.pulseInsight.service.JwtService;
import com.pulseInsight.service.SmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class JwtServiceImpl implements JwtService {

    @Autowired
    private OtpRepository otpRepo;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private SmsService smsService;
    @Override
    public void generateLoginOtp(OtpRequestDto otpRequestDto) throws IOException, InterruptedException {

        if ((otpRequestDto.getMobile() != null && otpRequestDto.getMobile().length () == 10) || otpRequestDto.getEmail() != null && !otpRequestDto.getEmail().isEmpty ()) {

            ExecutorService executorService = Executors.newFixedThreadPool(2);
            Optional<UserOtpEntity> userOtpEntityOptional = otpRepo.findByMobileNo (otpRequestDto.getMobile());
            if (userOtpEntityOptional.isEmpty ()) {
                Random random = new Random ();
                String otp = String.valueOf (random.nextInt (900000) + 100000);

                String subject = "Your OTP Code";
                String body = "Your OTP is: " + otp + "\nIt will expire in 3 minutes.";

                executorService.submit(() -> {
                    emailService.sendSimpleEmail (otpRequestDto.getEmail(),subject,body);
                });

               // smsService.sendOtp(mobileNumber, otp);
                UserOtpEntity userOtpEntity = new UserOtpEntity (otpRequestDto.getMobile(), otp);

                otpRepo.save (userOtpEntity);

            } else {
                UserOtpEntity userOtpEntity = userOtpEntityOptional.get ();
                Random random = new Random ();
                String otp = String.valueOf (random.nextInt (900000) + 100000);
                userOtpEntity.setOtp (otp);
                userOtpEntity.setAttemptCount (0);
                userOtpEntity.setBlockStatus (LocalDateTime.now ());
                userOtpEntity.setExpiryDate (LocalDateTime.now ().plusMinutes (3));
                String subject = "Your OTP Code";
                String body = "Your OTP is: " + otp + "\nIt will expire in 3 minutes.";

                emailService.sendSimpleEmail (otpRequestDto.getEmail(),subject,body);
                otpRepo.save (userOtpEntity);
            }
        } else {
            throw new PulseInsightMobileNoExceptions(ErrorConstant.MOBILE_NUMBER_ERROR);
        }
        // mobile

    }

    @Override
    public JwtToken generateJwtToken(String mobileNumber, String otp, String email, String ipAddress) {
        if (otp != null && otp.length () == 6) {

            Optional<UserOtpEntity> userOtpEntityOptional = otpRepo.findByMobileNo (mobileNumber);
            if(userOtpEntityOptional.isPresent ()) {
                UserOtpEntity userOtpEntity = userOtpEntityOptional.get ();

                if(blockStatus (userOtpEntity.getBlockStatus ())){
                    throw new PulseInsightOtpNotFoundException(ErrorConstant.USER_BLOCKED);
                }
                expiryTime (userOtpEntity.getExpiryDate ());
                String savedOtp = userOtpEntity.getOtp ();

                if (savedOtp != null && savedOtp.equals (otp) ) {
                    userOtpEntity.setOtp (null);
                    otpRepo.save (userOtpEntity);
                    customerService.addCustomer (mobileNumber,email,ipAddress);
                    JwtToken jwtToken = new JwtToken ();
                    Optional<CustomerEntity> customerEntityOptional = customerRepo.findByMobileNo (mobileNumber);
                    if(customerEntityOptional.isPresent ()){
                        CustomerEntity customer = customerEntityOptional.get ();
                        jwtToken.setToken (JwtUtil.generateToken (customer,ipAddress));

                    }
                    else {
                        throw new PulseInsightCustomerException(ErrorConstant.CUSTOMER_ERROR);
                    }

                    return jwtToken;
                }
                else{
                    Integer count = userOtpEntity.getAttemptCount ();
                    if(count >= 4){
                        LocalDateTime block = LocalDateTime.now ().plusMinutes (30);
                        userOtpEntity.setBlockStatus (block);
                        userOtpEntity.setAttemptCount (0);
                        otpRepo.save (userOtpEntity);
                        throw new PulseInsightOtpNotFoundException (ErrorConstant.ATTEMPT_EXCEEDED);
                    }
                    count=count+1;
                    userOtpEntity.setAttemptCount (count);
                    otpRepo.save (userOtpEntity);
                }
            }
        }
        throw new PulseInsightOtpNotFoundException (ErrorConstant.OTP_NOT_FOUND_ERROR);
    }

    public void expiryTime(LocalDateTime expireTime){
        LocalDateTime currentTime = LocalDateTime.now ();

        if(expireTime == null && currentTime.isAfter (expireTime) ){
            throw new PulseInsightOtpNotFoundException (ErrorConstant.OTP_EXPIRED);
        }
    }

    public boolean blockStatus(LocalDateTime block){
        LocalDateTime currentTime = LocalDateTime.now ();
         if(block != null && currentTime.isBefore (block)){
             return true;
         }
             return false;

    }
}


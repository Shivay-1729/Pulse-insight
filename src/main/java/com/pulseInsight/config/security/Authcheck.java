package com.pulseInsight.config.security;

import java.util.Optional;

import com.pulseInsight.config.JwtUtil;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import org.springframework.beans.factory.annotation.Autowired;

import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.repository.CustomerRepository;

import io.jsonwebtoken.Claims;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class Authcheck {


    private static CustomerRepository customerRepo;

    @Autowired
    public Authcheck(CustomerRepository customerRepo){
        Authcheck.customerRepo = customerRepo;
    }

    public static ResponseEntity<AuthResponseVo> checkAuth(String token) {

         if(!JwtUtil.isTokenValid(token)){
             throw new PulseInsightException(ErrorConstant.TOKEN_EXPIRED);
         }
        Claims claims = JwtUtil.extractAllClaims(token);
        String ip = claims.get("ipAddress").toString();
        // logger.info ("ip : {}",ip);
        String mobileNo = claims.get("mobileNo").toString();
        CustomerEntity customer = customerRepo.findByMobileNo(mobileNo)
                .orElseThrow(()-> new PulseInsightException(ErrorConstant.CUSTOMER_ERROR));

        if (!ip.equals(customer.getLoginIp())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponseVo(false, "Ip is Invalid"));
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(new AuthResponseVo(true,customer));
    }
}

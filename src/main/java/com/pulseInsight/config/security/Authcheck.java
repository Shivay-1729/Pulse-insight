package com.pulseInsight.config;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.repository.CustomerRepository;

import io.jsonwebtoken.Claims;

public class Authcheck {

    @Autowired
    private CustomerRepository customerRepo;

    public static boolean checkAuth(String token) {

        Claims claims = JwtUtil.extractAllClaims(token);
        String ip = claims.get("ipAddress").toString();
        // logger.info ("ip : {}",ip);
        String mobileNo = claims.get("mobileNo").toString();
        Optional<CustomerEntity> customerEntityOptional = customerRepo.findByMobileNo(mobileNo);
        CustomerEntity customer = customerEntityOptional.get();
        if (!ip.equals(customer.getLoginIp())) {
            return false;
        }
        String userName = JwtUtil.extractUserName(token);
        return true;
    }
}

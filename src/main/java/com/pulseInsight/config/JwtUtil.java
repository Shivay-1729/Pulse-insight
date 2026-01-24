package com.pulseInsight.config;

import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightAuthException;
import com.pulseInsight.repository.CustomerRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;

@Component
public class JwtUtil {

    // public static void main(String[] args) throws Exception {
    // KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
    // keyGen.init(256); // Use 384 or 512 for HS384 or HS512
    // SecretKey secretKey = keyGen.generateKey();
    // String encodedKey =
    // Base64.getEncoder().encodeToString(secretKey.getEncoded());
    // System.out.println("Secure JWT Key: " + encodedKey);
    // }

    private static String secretKey;

    @Value("${jwt.secret}")
    public void setSecretKey(String secretKey) {
        JwtUtil.secretKey = secretKey;
    }

    private static SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    @Autowired
    private CustomerRepository customerRepo;

    public static String generateToken(CustomerEntity customer, String ipAddress) {
        return Jwts.builder()
                .subject(customer.getId().toString())
                .claim("mobileNo", customer.getMobileNo())
                .claim("email", customer.getEmail())
                .claim("ipAddress", ipAddress)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getSignKey())
                .compact();
    }

    public static String extractUserName(String token) {
        try {
            return JwtUtil.extractAllClaims(token)
                    .getSubject();
        } catch (Exception e) {
            throw new PulseInsightAuthException(ErrorConstant.AUTH_ERROR);
        }

    }

    public static boolean isTokenValid(String token) {
        try {
            Claims claims = JwtUtil.extractAllClaims(token);
            return !claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    public static Claims extractAllClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSignKey())
                    .build()
                    .parseSignedClaims(token.replace("Bearer ", ""))
                    .getPayload();
        } catch (Exception e) {
            throw new PulseInsightAuthException(ErrorConstant.AUTH_ERROR);
        }
    }

    public static String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }

}

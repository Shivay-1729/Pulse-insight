package com.pulseInsight.config;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class CustomFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = JwtUtil.extractToken (request);
        //Claims claims = JwtUtil.extractAllClaims (token);

       // String userId = claims.getSubject();
        
//        if (!userId.equals()) {
//            throw new SecurityException("Token does not match user");
//        }
        log.info ("request url :: {}",request.getRequestURL ());
        filterChain.doFilter(request, response);

    }
}

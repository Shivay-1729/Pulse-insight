package com.pulseInsight.config;


import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import com.pulseInsight.repository.CustomerRepository;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.lang.reflect.Method;
import java.util.Optional;
@Slf4j
@Component
public class CustomInterceptor implements HandlerInterceptor {
    @Autowired
    private CustomerRepository customerRepo;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        log.info("pre Handle logic here");

        String uri = request.getRequestURI();
        if (uri.startsWith("/v3/api-docs") || uri.startsWith("/swagger-ui") || uri.equals("/swagger-ui.html")) {
            return true; // allow
        }
         final Logger logger = LoggerFactory.getLogger(CustomInterceptor.class);
        logger.info("Handler class: {}", handler.getClass().getName());
        if (handler instanceof HandlerMethod) {
            Method method = ((HandlerMethod) handler).getMethod();

            NotSecure annotation = method.getAnnotation(NotSecure.class);
            if (annotation != null) {
                String action = annotation.value();
                log.info("Tracking action:"+action);

                // You can log, audit, or trigger custom logic here
                return true;
            }else{
                String authHeader= request.getHeader("Authorization");
                //ScopedValue<UserDetailHandler> scopedValue=ScopedValue.newInstance();
                if(authHeader == null || !JwtUtil.isTokenValid(authHeader)){
                 response.setStatus (HttpServletResponse.SC_UNAUTHORIZED);
                 response.getWriter ().write ("Invalid or Expired Token");
                }
                Claims claims = JwtUtil.extractAllClaims (authHeader);
                String ip = claims.get ("ipAddress").toString ();
                // logger.info ("ip : {}",ip);
                String mobileNo = claims.get("mobileNo").toString ();
                Optional<CustomerEntity> customerEntityOptional = customerRepo.findByMobileNo (mobileNo);
                CustomerEntity customer = customerEntityOptional.get ();
                if(!ip.equals (customer.getLoginIp ())){
                    return false;
                }
                String userName= JwtUtil.extractUserName(authHeader);
                return true;
            }
        }
        throw new PulseInsightException(ErrorConstant.RESOURCE_ERROR);
    }

//    @Override
//    public void postHandle(HttpServletRequest request,
//                           HttpServletResponse response,
//                           Object handler,
//                           ModelAndView modelAndView) throws Exception {
//        System.out.println("Post Handle logic here");
//    }
//
//    @Override
//    public void afterCompletion(HttpServletRequest request,
//                                HttpServletResponse response,
//                                Object handler,
//                                Exception ex) throws Exception {
//        System.out.println("After Completion logic here");
//    }

}

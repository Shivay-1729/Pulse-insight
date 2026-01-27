package com.pulseInsight.config.security;

import com.google.gson.Gson;
import com.pulseInsight.config.JwtUtil;
import com.pulseInsight.config.NotSecure;
import com.pulseInsight.config.security.UserDetailHandler;
import com.pulseInsight.config.UserDetails;
import com.pulseInsight.config.security.Authcheck;
import com.pulseInsight.config.security.UserDetailHandler;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.lang.reflect.Method;

@Slf4j
@Component
public class CustomInterceptor implements HandlerInterceptor {
    private final Gson gson;

    public CustomInterceptor(Gson gson) {
        this.gson = gson;
    }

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
                log.info("Tracking action:" + action);

                // You can log, audit, or trigger custom logic here
                return true;
            } else {
                String authHeader = request.getHeader("Authorization");
                // ScopedValue<UserDetailHandler> scopedValue=ScopedValue.newInstance();
                if (authHeader == null || !JwtUtil.isTokenValid(authHeader)) {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Invalid or Expired Token");
                }
              ResponseEntity<AuthResponseVo> validationResponse =  Authcheck.checkAuth(authHeader);

                if(!validationResponse.getStatusCode().is2xxSuccessful()){
                    log.info("validation is Failed");
                }
                AuthResponseVo customResponse = validationResponse.getBody();
                assert customResponse != null;
                UserDetails userDetail = gson.fromJson(gson.toJson(customResponse.getData()), UserDetails.class);

                userDetail.setThreadId(Thread.currentThread().getId());

                UserDetailHandler.setUserDetails(userDetail);
                log.info("UserDetailsHandler userDetails" +UserDetailHandler.getUserDetails());

                return true;
            }
        }
        throw new PulseInsightException(ErrorConstant.RESOURCE_ERROR);
    }

    // @Override
    // public void postHandle(HttpServletRequest request,
    // HttpServletResponse response,
    // Object handler,
    // ModelAndView modelAndView) throws Exception {
    // System.out.println("Post Handle logic here");
    // }
    //
    // @Override
    // public void afterCompletion(HttpServletRequest request,
    // HttpServletResponse response,
    // Object handler,
    // Exception ex) throws Exception {
    // System.out.println("After Completion logic here");
    // }

}

package com.pulseInsight.config.security;

import com.pulseInsight.config.UserDetails;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetailHandler {
    private static final ThreadLocal<UserDetails> userDetails = new ThreadLocal<>();

    public static UserDetails getUserDetails() {
        return userDetails.get();
    }

    public static void setUserDetails(UserDetails userDetail) {
        userDetails.set(userDetail);
    }

    public static void clearUserDetails() {
        userDetails.remove();
    }

}

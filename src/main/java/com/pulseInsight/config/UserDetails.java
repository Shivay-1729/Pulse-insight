package com.pulseInsight.config;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetails {
    private String userId;
    private String userName;
    private String authority;
    private String emailId;
    private String profileName;
    private Long threadId;

}

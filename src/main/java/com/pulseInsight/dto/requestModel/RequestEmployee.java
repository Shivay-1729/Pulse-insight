package com.pulseInsight.dto.requestModel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestEmployee {
     private String name;
     private String email;
     private String mobileNo;
     private String department;
     private String createdBy;
     private String status;
}

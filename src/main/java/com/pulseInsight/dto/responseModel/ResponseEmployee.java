package com.pulseInsight.dto.responseModel;


import com.pulseInsight.entity.EmployeeEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ResponseEmployee {
    private String name;
    private String email;
    private String mobileNo;
    private String department;
    private LocalDateTime createdAt;

    public ResponseEmployee(EmployeeEntity employee){
        this.name = employee.getName ();
        this.email = employee.getEmail ();
        this.department = employee.getDepartment ();
        this.createdAt = employee.getCreatedAt ();
        this.mobileNo = employee.getMobileNo ();
    }
}

package com.pulseInsight.entity;


import com.pulseInsight.dto.requestModel.RequestEmployee;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "employee")
@Getter
@Setter
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "employee_name")
    private String name;
    @Column(name = "employee_email")
    private String email;
    @Column(name = "mobile_no")
    private String mobileNo;
    @Column(name = "employee_department")
    private String department;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "employee_status")
     private String status;



    public EmployeeEntity(RequestEmployee request) {
        this.name = request.getName ();
        this.email = request.getEmail ();
        this.department = request.getDepartment ();
        this.createdAt = LocalDateTime.now ();
        this.createdBy = request.getCreatedBy ();
        this.status = request.getStatus();
        this.mobileNo = request.getMobileNo ();
    }

    public EmployeeEntity() {

    }
}

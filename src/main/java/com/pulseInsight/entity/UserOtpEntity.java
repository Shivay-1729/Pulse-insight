package com.pulseInsight.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_otp")
@Setter
@Getter
public class UserOtpEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "otp")
    private String otp;

    @Column(name = "mobile_no")
    private String mobileNo;

    @Column(name = "otp_generate_time")
    private LocalDateTime generateDate;

    @Column(name = "otp_expiry_time")
    private LocalDateTime expiryDate;

    @Column(name = "user_attempt_count")
    private Integer attemptCount;

    @Column(name = "blocked_time")
    private LocalDateTime blockStatus;

    public UserOtpEntity(){}
    public UserOtpEntity(String mobileNumber, String otp) {
       this.otp = otp;
       this.mobileNo = mobileNumber;
       this.generateDate = LocalDateTime.now ();
       this.expiryDate = LocalDateTime.now ().plusMinutes (3);
       this.attemptCount = 0;
       this.blockStatus = LocalDateTime.now ();
    }
}

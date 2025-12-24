package com.pulseInsight.repository;


import com.pulseInsight.entity.UserOtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<UserOtpEntity,Long>{

    Optional<UserOtpEntity> findByMobileNo(String mobileNumber);

    @Query("Select o.otp FROM UserOtpEntity o WHERE o.mobileNo = :mobileNo")
    String findOtpByMobileNo(@Param ("mobileNo") String mobileNumber);
}

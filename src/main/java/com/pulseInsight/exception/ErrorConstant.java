package com.pulseInsight.exception;

import lombok.Getter;

@Getter
public enum ErrorConstant {

    GENERAL_ERROR("ERR000","Something went wrong!"),
    USER_RESISTER_ERROR("ERR001","customer already registered!"),
    OTP_NOT_FOUND_ERROR("ERR002","otp does not match"),
    AUTH_ERROR("ERR003","Invalid Token"),
    MOBILE_NUMBER_ERROR("ERR004","Mobile number is not correct"),
    ATTEMPT_EXCEEDED("ERR005","Number of attempt is exceeded from limit"),
    USER_BLOCKED("ERR006","User is blocked"),
    OTP_EXPIRED("ERR007","otp is expired"),
    SOMETHING_MISSING("ERR008","Something missing"),
    PACKAGE_Error("ERR0014","Package is not Found"),
    BOOKING_ERROR("ERR009","Booking not found"),
    CUSTOMER_ERROR("ERR0010","Customer is not found"),
    RESOURCE_ERROR("ERR0011","api not fount"),
    EMPLOYEE_ERROR("ERR0012","Employee not found"),
    TOKEN_EXPIRED("ERR0013","Token is Expired"),
    TEST_ERROR("ERR0015","Test not Found");

    private String code;
    private String msg;


     ErrorConstant(String code,String msg){
        this.code=code;
        this.msg=msg;
    }



}

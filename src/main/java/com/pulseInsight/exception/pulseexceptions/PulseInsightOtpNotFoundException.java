package com.pulseInsight.exception.pulseexceptions;


import com.pulseInsight.exception.ErrorConstant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PulseInsightOtpNotFoundException extends RuntimeException{
    private String code;
    private String errorDetails;

    public PulseInsightOtpNotFoundException(String code,String errorDetails){
        this.code = code;
        this.errorDetails = errorDetails;
    }
    public PulseInsightOtpNotFoundException(ErrorConstant errorConstant){
        this.code = errorConstant.getCode ();
        this.errorDetails = errorConstant.getMsg ();
    }
}

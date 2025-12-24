package com.pulseInsight.exception.pulseexceptions;


import com.pulseInsight.exception.ErrorConstant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PulseInsightNotFountException extends RuntimeException{
    private String code;
    private String errorDetails;

    public PulseInsightNotFountException(String code, String errorDetails){
        this.code = code;
        this.errorDetails = errorDetails;
    }
    public PulseInsightNotFountException(ErrorConstant errorConstant){
        this.code = errorConstant.getCode ();
        this.errorDetails = errorConstant.getMsg ();
    }
}

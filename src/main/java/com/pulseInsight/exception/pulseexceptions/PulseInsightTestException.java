package com.pulseInsight.exception.pulseexceptions;


import com.pulseInsight.exception.ErrorConstant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PulseInsightTestException extends RuntimeException{

    private String code;
    private String message;

    public PulseInsightTestException(String code,String message){
        this.code = code;
        this.message = message;
    }

    public PulseInsightTestException(ErrorConstant errorConstant){
        this.code = errorConstant.getCode();
        this.message = errorConstant.getMsg();
    }
}

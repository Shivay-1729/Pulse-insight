package com.pulseInsight.exception.pulseexceptions;


import com.pulseInsight.exception.ErrorConstant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PulseInsightCustomerException extends RuntimeException{
    private String code;
    private String errorDetail;


    public PulseInsightCustomerException(String code,String errorMessage){
        this.code = code;
        this.errorDetail=errorMessage;
    }

    public PulseInsightCustomerException(ErrorConstant errorConstant){
        this.code=errorConstant.getCode ();
        this.errorDetail=errorConstant.getMsg ();
    }
}

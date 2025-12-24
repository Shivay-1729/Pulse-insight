package com.pulseInsight.exception.pulseexceptions;


import com.pulseInsight.exception.ErrorConstant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PulseInsightException extends RuntimeException{

    private String code;
    //private String errorMessage;
    private String errorDetail;


    public PulseInsightException(String code,String errorMessage){
        //super(errorMessage);
        this.code = code;
        //this.errorMessage = errorMessage;
        this.errorDetail=errorMessage;
    }

    public PulseInsightException(ErrorConstant errorConstant){
        this.code=errorConstant.getCode ();
        this.errorDetail=errorConstant.getMsg ();
    }



}

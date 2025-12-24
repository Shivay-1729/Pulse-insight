package com.pulseInsight.config;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomResponse {

    private Boolean isSuccess;
    private Object data;



    public <T> T getResponse(boolean isSuccess,T t){
        this.isSuccess=isSuccess;
        this.data=t;

        return  t;
    }
}

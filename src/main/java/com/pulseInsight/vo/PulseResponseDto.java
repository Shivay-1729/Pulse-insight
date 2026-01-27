package com.pulseInsight.vo;

import com.pulseInsight.enums.SuccessCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@Getter
@Setter
public class PulseResponseDto {
    private final Object code;
    private final String message;
    private Map<String,Object> metaInfo;
    private final Object data;


    public PulseResponseDto(Object infoCode, String message) {
       this(infoCode,message,null);
    }

    public PulseResponseDto(Object code, String message,Object data) {
        this(code,message,data,null);
    }

    public PulseResponseDto(Object code, String message,Object data,Map<String,Object> metaInfo) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.metaInfo = metaInfo;
    }

    public static ResponseEntity<PulseResponseDto> success(){
        return ResponseEntity.ok(new PulseResponseDto(
                SuccessCode.Generally_SUCCESS_MESSAGES.getCode(),
                SuccessCode.Generally_SUCCESS_MESSAGES.getMessage()));

    }

    public static ResponseEntity<PulseResponseDto> success(Object data){
        return ResponseEntity.ok(new PulseResponseDto(
                SuccessCode.Generally_SUCCESS_MESSAGES.getCode(),
                SuccessCode.Generally_SUCCESS_MESSAGES.getMessage(),data));
    }

    public static ResponseEntity<PulseResponseDto> ok(Object data){
        return ResponseEntity.ok(new PulseResponseDto(
                SuccessCode.Generally_SUCCESS_MESSAGES.getCode(),
                SuccessCode.Generally_SUCCESS_MESSAGES.getMessage(),data));
    }

}

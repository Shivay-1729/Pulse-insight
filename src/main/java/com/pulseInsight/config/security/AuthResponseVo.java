package com.pulseInsight.config.security;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor
public class AuthResponseVo {
   private Object data;
    private boolean isSuccess;

    public AuthResponseVo(boolean b, Object data) {
        this.isSuccess = b;
        this.data   = data;
    }
}

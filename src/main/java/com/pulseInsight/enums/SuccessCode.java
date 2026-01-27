package com.pulseInsight.enums;

import lombok.Getter;


@Getter
public enum SuccessCode {

    Generally_SUCCESS_MESSAGES("INFO001","SUCCESS");

    private final String code;
    private final String message;
    SuccessCode(String code, String success) {
        this.code = code;
        this.message = success;
    }

}

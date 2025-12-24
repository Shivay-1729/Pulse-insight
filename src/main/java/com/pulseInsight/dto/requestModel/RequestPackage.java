package com.pulseInsight.dto.requestModel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestPackage {
    private Integer parameter;
    private String name;
    private Long price;
    private String desc;
    private String status;
}

package com.pulseInsight.dto.requestModel;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PackageTestRequest {
    private String packageName;
    private List<String> tests;
}

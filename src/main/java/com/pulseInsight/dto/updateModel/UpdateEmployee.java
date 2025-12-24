package com.pulseInsight.dto.updateModel;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateEmployee {
    private String email;
    private String department;
    private LocalDateTime createdAt;
}

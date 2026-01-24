package com.pulseInsight.dto.responseModel;


import com.pulseInsight.entity.TestEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ResponseTest {
    private String name;
    private String desc;
    private Long price;
    private LocalDateTime createdAt;

    public ResponseTest(TestEntity test){
        this.name = test.getName ();
        this.desc = test.getDesc ();
        this.price = test.getPrice ();
        this.createdAt = test.getCreatedAt ();
    }
}


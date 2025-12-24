package com.pulseInsight.dto.responseModel;



import com.pulseInsight.entity.PackageEntity;
import com.pulseInsight.entity.TestEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ResponsePackage {
    private Integer parameter;
    private String name;
    private Long price;
    private String desc;
    private String status;
    private List<TestEntity> tests;


    public ResponsePackage(PackageEntity packageEntity) {
        this.parameter = packageEntity.getParameter ();
        this.name = packageEntity.getName ();
        this.price = packageEntity.getPrice ();
        this.desc = packageEntity.getDesc ();
        this.tests = packageEntity.getTests ();
        this.status = packageEntity.getStatus ();
    }
}

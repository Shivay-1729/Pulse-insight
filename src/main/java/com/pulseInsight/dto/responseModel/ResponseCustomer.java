package com.pulseInsight.dto.responseModel;


import com.pulseInsight.entity.CustomerEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseCustomer {
    private String name;
    private String mobileNo;
    private String address;
    private String location;
    private String status;
    public ResponseCustomer(CustomerEntity customerEntity){
        this.name = customerEntity.getName ();
        this.mobileNo = customerEntity.getMobileNo ();
        this.address = customerEntity.getAddress ();
        this.location = customerEntity.getLocation ();
        this.status = customerEntity.getStatus ();
    }
}

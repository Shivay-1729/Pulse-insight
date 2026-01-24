package com.pulseInsight.service;



import com.pulseInsight.dto.responseModel.ResponseCustomer;
import com.pulseInsight.dto.updateModel.UpdateCustomer;
import com.pulseInsight.entity.BookingEntity;

import java.util.List;
import java.util.Map;

public interface CustomerService {
    List<ResponseCustomer> getAllCustomer();

    void addCustomer(String mobileNo,String email,String ipAddress);

    ResponseCustomer updateCustomer(UpdateCustomer update);

    void deleteCustomer(Long id,String status);


    Map<Long, List<BookingEntity>> getBookingsAndCustomer();
}

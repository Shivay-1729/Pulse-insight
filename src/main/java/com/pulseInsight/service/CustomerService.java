package com.pulseInsight.service;

import com.pi.nsight.dto.responseModel.ResponseCustomer;
import com.pi.nsight.dto.updateModel.UpdateCustomer;
import com.pi.nsight.entity.BookingEntity;

import java.util.List;
import java.util.Map;

public interface CustomerService {
    List<ResponseCustomer> getAllCustomer();

    void addCustomer(String mobileNo,String email,String ipAddress);

    ResponseCustomer updateCustomer(UpdateCustomer update);

    void deleteCustomer(Long id,String status);


    Map<Long, List<BookingEntity>> getBookingsAndCustomer();
}

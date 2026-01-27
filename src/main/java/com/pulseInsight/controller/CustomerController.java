package com.pulseInsight.controller;

import com.pulseInsight.dto.responseModel.ResponseCustomer;
import com.pulseInsight.dto.updateModel.UpdateCustomer;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.service.CustomerService;
import com.pulseInsight.vo.PulseResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    @Autowired
    private CustomerService service;

    @GetMapping("fetch")
    public ResponseEntity<PulseResponseDto> getAllCustomers(){
        return PulseResponseDto.success(service.getAllCustomer());
    }


   @PutMapping("update")
    public ResponseEntity<PulseResponseDto> updateCustomer(@RequestBody UpdateCustomer update){
        return PulseResponseDto.success(service.updateCustomer(update));
    }

    @DeleteMapping("delete")
    public ResponseEntity<PulseResponseDto> deleteCustomer(@RequestParam Long id,@RequestParam String status){
        service.deleteCustomer(id,status);
        return PulseResponseDto.success();
    }

    @GetMapping("bookings")
     public ResponseEntity<PulseResponseDto> getBookingsById(){
        return PulseResponseDto.success(service.getBookingsAndCustomer());
     }

}

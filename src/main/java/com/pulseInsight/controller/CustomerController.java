package com.pulseInsight.controller;

import com.pulseInsight.dto.responseModel.ResponseCustomer;
import com.pulseInsight.dto.updateModel.UpdateCustomer;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CustomerController {
    @Autowired
    private CustomerService service;

    @GetMapping("/customer")
    public List<ResponseCustomer> getAllCustomers(){
        return service.getAllCustomer();
    }


   @PutMapping("/customer")
    public ResponseEntity<ResponseCustomer> updateCustomer(@RequestBody UpdateCustomer update){
        return ResponseEntity.ok (service.updateCustomer(update));
    }

    @DeleteMapping("/customer")
    public void deleteCustomer(@RequestParam Long id,@RequestParam String status){
        service.deleteCustomer(id,status);
    }

    @GetMapping("/customer/bookings")
     public ResponseEntity<Map<Long,List<BookingEntity>>> getBookingsById(){
        return ResponseEntity.ok (service.getBookingsAndCustomer());
     }

}

package com.pulseInsight.controller;


import com.pulseInsight.config.NotSecure;
import com.pulseInsight.dto.responseModel.BookingResponse;
import com.pulseInsight.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
//@Scope ("request")
public class BookingController {

    @Autowired
    private BookingService service;


    @PostMapping("/booking/package/{customerId}/{packageId}")
   public ResponseEntity<BookingResponse> saveBookingPackage(@PathVariable(name = "customerId") Long customerId, @PathVariable(name = "packageId") Long packageId){
      return ResponseEntity.ok (service.saveBookingPackage(customerId,packageId));
   }
   @PostMapping("/booking/test/{customerId}/{testId}")
   public ResponseEntity<BookingResponse> saveBookingsTest(@PathVariable(name = "customerId") Long customerId,@PathVariable(name = "testId" ) Long testId){
      return ResponseEntity.ok (service.saveBookingTest(customerId,testId));
   }

   @GetMapping("/booking/{customerId}")
   @NotSecure
   public ResponseEntity<List<BookingResponse>> getBookingCustomer(@PathVariable Long customerId){
        System.out.println (service);
        return ResponseEntity.ok (service.getBookings (customerId));
   }

   @DeleteMapping("booking/{bookingId}")
   public ResponseEntity<String> deleteBooking(@PathVariable Long id){
        return ResponseEntity.ok (service.deleteBooking(id));
   }


}

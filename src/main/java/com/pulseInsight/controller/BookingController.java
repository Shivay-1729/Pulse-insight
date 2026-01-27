package com.pulseInsight.controller;


import com.pulseInsight.config.NotSecure;
import com.pulseInsight.dto.responseModel.BookingResponse;
import com.pulseInsight.service.BookingService;
import com.pulseInsight.vo.PulseResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/booking")
//@Scope ("request")
public class BookingController {

    @Autowired
    private BookingService service;


    @PostMapping("package/{customerId}/{packageId}")
   public ResponseEntity<PulseResponseDto> saveBookingPackage(@PathVariable(name = "customerId") Long customerId,
                                                              @PathVariable(name = "packageId") Long packageId){
      return PulseResponseDto.success(service.saveBookingPackage(customerId,packageId));
   }
   @PostMapping("test/{customerId}/{testId}")
   public ResponseEntity<PulseResponseDto> saveBookingsTest(@PathVariable(name = "customerId") Long customerId,
                                                           @PathVariable(name = "testId" ) Long testId){
      return PulseResponseDto.success(service.saveBookingTest(customerId,testId));
   }

   @GetMapping("{customerId}")
   @NotSecure
   public ResponseEntity<PulseResponseDto> getBookingCustomer(@PathVariable Long customerId){

        return PulseResponseDto.success(service.getBookings (customerId));
   }

   @DeleteMapping("{bookingId}")
   public ResponseEntity<PulseResponseDto> deleteBooking(@PathVariable Long id){
        service.deleteBooking(id);
        return PulseResponseDto.success();
   }


}

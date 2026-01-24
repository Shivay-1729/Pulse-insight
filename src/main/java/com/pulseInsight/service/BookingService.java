package com.pulseInsight.service;



import com.pulseInsight.dto.responseModel.BookingResponse;

import java.util.List;

/**
 *
 */
public interface BookingService {
    List<BookingResponse> getBookings(Long id);

   BookingResponse saveBookingTest(Long customerId,Long testId);

    BookingResponse saveBookingPackage(Long customerId, Long packageId);

    String deleteBooking(Long id);
}

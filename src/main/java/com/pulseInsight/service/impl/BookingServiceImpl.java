package com.pulseInsight.service.impl;


import com.pulseInsight.dto.responseModel.BookingResponse;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.entity.PackageEntity;
import com.pulseInsight.entity.TestEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightBookingException;
import com.pulseInsight.exception.pulseexceptions.PulseInsightCustomerException;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import com.pulseInsight.exception.pulseexceptions.PulseInsightTestException;
import com.pulseInsight.repository.BookingRepository;
import com.pulseInsight.repository.CustomerRepository;
import com.pulseInsight.repository.PackageRepository;
import com.pulseInsight.repository.TestRepository;
import com.pulseInsight.service.BookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@Slf4j
public class BookingServiceImpl implements BookingService {

    @Autowired
    private PackageRepository packageRepo;
    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private TestRepository testRepo;

    private final CustomerRepository customerRepo;


    @Autowired
    public BookingServiceImpl(CustomerRepository customerRepo){
        this.customerRepo=customerRepo;
        log.info("BookingServiceImpl object created");
    }

    @Override
    public BookingResponse saveBookingPackage(Long customerId, Long packageId) {
       CustomerEntity customerEntity = customerRepo.findById (customerId).
               orElseThrow(()-> new PulseInsightCustomerException(ErrorConstant.CUSTOMER_ERROR));
        PackageEntity packageEntity= packageRepo.findById (packageId).
                orElseThrow(() -> new PulseInsightException(ErrorConstant.PACKAGE_Error));


            BookingEntity bookingEntity = new BookingEntity (packageEntity,customerEntity);
            BookingEntity saved = bookingRepo.save (bookingEntity);
            return new BookingResponse (saved);


    }

    @Override
    public void deleteBooking(Long id) {
        BookingEntity bookingEntity = bookingRepo.findById (id).
                orElseThrow(()-> new PulseInsightBookingException(ErrorConstant.BOOKING_ERROR));
            bookingRepo.delete (bookingEntity);

    }

    @Override
    public List<BookingResponse> getBookings(Long id) {
        CustomerEntity customerEntity = customerRepo.findById (id).
                orElseThrow(()-> new PulseInsightCustomerException(ErrorConstant.CUSTOMER_ERROR));

            List<BookingEntity> bookingEntities = customerEntity.getBookings ();

             return bookingEntities.stream ()
                     .map (BookingResponse::new).toList ();

    }

    @Override
    public BookingResponse saveBookingTest(Long customerId, Long testId) {
        CustomerEntity customerEntity = customerRepo.findById (customerId)
                .orElseThrow(()-> new PulseInsightCustomerException(ErrorConstant.CUSTOMER_ERROR));
        TestEntity testEntity = testRepo.findById (testId).
                orElseThrow(() -> new PulseInsightTestException(ErrorConstant.TEST_ERROR));

            BookingEntity bookingEntity = new BookingEntity (testEntity,customerEntity);
            return new BookingResponse (bookingRepo.save (bookingEntity));

    }


}

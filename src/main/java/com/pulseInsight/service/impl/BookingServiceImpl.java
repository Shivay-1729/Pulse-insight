package com.pulseInsight.service.impl;


import com.pulseInsight.dto.responseModel.BookingResponse;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.entity.PackageEntity;
import com.pulseInsight.entity.TestEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightBookingException;
import com.pulseInsight.exception.pulseexceptions.PulseInsightCustomerException;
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


    public BookingServiceImpl(CustomerRepository customerRepo){
        this.customerRepo=customerRepo;
        log.info("BookingServiceImpl object created");
    }

    @Override
    public BookingResponse saveBookingPackage(Long customerId, Long packageId) {
       Optional<CustomerEntity> customerEntityOptional = customerRepo.findById (customerId);
        Optional<PackageEntity> packageEntityOptional = packageRepo.findById (packageId);
        if(packageEntityOptional.isPresent () && customerEntityOptional.isPresent ()){
            PackageEntity packageEntity = packageEntityOptional.get ();
            CustomerEntity customerEntity = customerEntityOptional.get ();
            BookingEntity bookingEntity = new BookingEntity (packageEntity,customerEntity);
            BookingEntity saved = bookingRepo.save (bookingEntity);
            return new BookingResponse (saved);
        }
   throw new PulseInsightBookingException (ErrorConstant.SOMETHING_MISSING);
    }

    @Override
    public String deleteBooking(Long id) {
        Optional<BookingEntity> bookingEntityOptional = bookingRepo.findById (id);
        if(bookingEntityOptional.isPresent ()){
            BookingEntity booking = bookingEntityOptional.get ();
            bookingRepo.delete (booking);
            return "Deleted";
        }
        throw new PulseInsightBookingException(ErrorConstant.BOOKING_ERROR);
    }

    @Override
    public List<BookingResponse> getBookings(Long id) {
        Optional<CustomerEntity> customerEntityOptional = customerRepo.findById (id);
        if(customerEntityOptional.isPresent ()){
            CustomerEntity customerEntity = customerEntityOptional.get ();
            List<BookingEntity> bookingEntities = customerEntity.getBookings ();


//             for(BookingEntity booking: customerEntity.getBookings ()){
//                 BookingResponse bookingResponse = new BookingResponse (booking);
//                 bookingResponses.add (bookingResponse);
//             }
             return bookingEntities.stream ()
                     .map (BookingResponse::new).toList ();
        }
        throw new PulseInsightCustomerException(ErrorConstant.CUSTOMER_ERROR);
    }

    @Override
    public BookingResponse saveBookingTest(Long customerId, Long testId) {
        Optional<CustomerEntity> customerEntityOptional = customerRepo.findById (customerId);
        Optional<TestEntity> testEntityOptional = testRepo.findById (testId);
        if(testEntityOptional.isPresent () && customerEntityOptional.isPresent ()){
            TestEntity testEntity = testEntityOptional.get ();
            CustomerEntity customerEntity = customerEntityOptional.get ();
            BookingEntity bookingEntity = new BookingEntity (testEntity,customerEntity);
            return new BookingResponse (bookingRepo.save (bookingEntity));
        }
        throw new PulseInsightCustomerException (ErrorConstant.CUSTOMER_ERROR);
    }


}

package com.pulseInsight.service.impl;


import com.pulseInsight.dto.responseModel.ResponseCustomer;
import com.pulseInsight.dto.updateModel.UpdateCustomer;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.entity.CustomerEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import com.pulseInsight.repository.CustomerRepository;
import com.pulseInsight.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<ResponseCustomer> getAllCustomer() {
        List<CustomerEntity> customerEntities = customerRepository.findAll ();

      return   customerEntities.stream ()
                .map (ResponseCustomer::new).collect (Collectors.toList ());

    }

    @Override
    public void addCustomer(String mobileNo,String email,String ipAddress) {
        Optional<CustomerEntity> customerOptional = customerRepository.findByMobileNo (mobileNo);
        if (customerOptional.isEmpty ()) {
            String status = "Active";
            CustomerEntity customerEntity = new CustomerEntity (mobileNo,email,status,ipAddress);
            customerRepository.save (customerEntity);
        }
    }

    @Override
    public ResponseCustomer updateCustomer(UpdateCustomer update) {
        Optional<CustomerEntity> customerOptional = customerRepository.findByMobileNo (update.getMobileNo ());
        if (customerOptional.isPresent ()) {
            boolean flag = false;
            CustomerEntity customerEntity = customerOptional.get ();
            if (update.getName () != null && !update.getName ().isEmpty ()) {
                customerEntity.setName (update.getName ());
                flag = true;
            }
            if (update.getLocation () != null && !update.getLocation ().isEmpty ()) {
                customerEntity.setLocation (update.getLocation ());
                flag = true;
            }
            if (flag) {
                CustomerEntity saved = customerRepository.save (customerEntity);
                return new ResponseCustomer (saved);
            }else{
                return new ResponseCustomer (customerEntity);
            }
        }
        else {
            throw new PulseInsightException(ErrorConstant.GENERAL_ERROR.getCode (),ErrorConstant.GENERAL_ERROR.getMsg ());
        }
    }

    @Override
    public void deleteCustomer(Long id,String status) {
         Optional<CustomerEntity> customer = customerRepository.findById (id);
         if(customer.isPresent ()){
             CustomerEntity custom =customer.get ();
             custom.setStatus (status);
             customerRepository.save (custom);
         }
         else {
             throw new PulseInsightException (ErrorConstant.CUSTOMER_ERROR);
         }
    }

    @Override
    public Map<Long, List<BookingEntity>> getBookingsAndCustomer() {
        List<CustomerEntity> customerEntities = customerRepository.findAll ();

        return customerEntities.stream ().collect (Collectors.toMap (CustomerEntity::getId
                , CustomerEntity::getBookings));
    }


}

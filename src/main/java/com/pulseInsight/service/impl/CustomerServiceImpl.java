package com.pulseInsight.service.impl;

import com.pi.nsight.dto.responseModel.ResponseCustomer;
import com.pi.nsight.dto.updateModel.UpdateCustomer;
import com.pi.nsight.entity.BookingEntity;
import com.pi.nsight.entity.CustomerEntity;
import com.pi.nsight.exception.ErrorConstant;
import com.pi.nsight.exception.pulseexceptions.PulseInsightException;
import com.pi.nsight.repository.CustomerRepository;
import com.pi.nsight.service.CustomerService;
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
//        List<ResponseCustomer> customerList = new ArrayList<> ();
//
//        for (CustomerEntity customerEntity : customerEntities) {
//            ResponseCustomer res = new ResponseCustomer (customerEntity);
//            customerList.add (res);
//        }
//
//        return customerList;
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
            throw new PulseInsightException (ErrorConstant.GENERAL_ERROR.getCode (),ErrorConstant.GENERAL_ERROR.getMsg ());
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

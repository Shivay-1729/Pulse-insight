package com.pulseInsight.service.impl;

import com.pulseInsight.dto.requestModel.RequestEmployee;
import com.pulseInsight.dto.responseModel.ResponseEmployee;
import com.pulseInsight.dto.updateModel.UpdateEmployee;
import com.pulseInsight.entity.EmployeeEntity;
import com.pulseInsight.exception.ErrorConstant;
import com.pulseInsight.exception.pulseexceptions.PulseInsightEmployeeException;
import com.pulseInsight.repository.EmployeeRepository;
import com.pulseInsight.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;
    @Override
    public List<ResponseEmployee> getAllEmployee() {
        List<EmployeeEntity> employeeEntities = employeeRepo.findAll ();
        return employeeEntities.stream ()
                .map (ResponseEmployee::new)
                .toList ();

    }

    @Override
    public ResponseEmployee addEmployee(RequestEmployee request) {
        Optional<EmployeeEntity> employeeEntityOptional = employeeRepo.findByEmail(request.getEmail ());

        if(employeeEntityOptional.isEmpty()){
            EmployeeEntity employeeEntity = new EmployeeEntity (request);
            return new ResponseEmployee (employeeRepo.save (employeeEntity));
        }

            throw new PulseInsightEmployeeException(ErrorConstant.EMPLOYEE_ERROR);

    }

    @Override
    public ResponseEmployee updateEmployee(UpdateEmployee updateEmployee) {

        EmployeeEntity employee = employeeRepo.findByEmail (updateEmployee.getEmail ())
                .orElseThrow(() ->new PulseInsightEmployeeException (ErrorConstant.EMPLOYEE_ERROR) );



            if(updateEmployee.getDepartment () != null && !updateEmployee.getDepartment ().isEmpty ()){
                employee.setDepartment (updateEmployee.getDepartment ());

            }
            if(updateEmployee.getCreatedAt () != null && updateEmployee.getCreatedAt().isAfter(employee.getCreatedAt())){
                 employee.setCreatedAt (updateEmployee.getCreatedAt ());

            }

                return new ResponseEmployee (employeeRepo.save (employee));



    }

    @Override
    public void deleteEmployee(String email, String status) {
        EmployeeEntity employee = employeeRepo.findByEmail (email)
                .orElseThrow(() -> new PulseInsightEmployeeException (ErrorConstant.EMPLOYEE_ERROR));

            employee.setStatus (status);
            employeeRepo.save (employee);


    }
}

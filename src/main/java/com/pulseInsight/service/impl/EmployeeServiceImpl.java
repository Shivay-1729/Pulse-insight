package com.pulseInsight.service.impl;

import com.pi.nsight.dto.requestModel.RequestEmployee;
import com.pi.nsight.dto.responseModel.ResponseEmployee;
import com.pi.nsight.dto.updateModel.UpdateEmployee;
import com.pi.nsight.entity.EmployeeEntity;
import com.pi.nsight.exception.ErrorConstant;
import com.pi.nsight.exception.pulseexceptions.PulseInsightEmployeeException;
import com.pi.nsight.repository.EmployeeRepository;
import com.pi.nsight.service.EmployeeService;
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
                .map (employee -> {
                    return new ResponseEmployee (employee);
                })
                .toList ();
//        List<ResponseEmployee> responseEmployees = new ArrayList<> ();
//
//        for(EmployeeEntity employee:employeeEntities){
//            ResponseEmployee responseEmployee = new ResponseEmployee (employee);
//            responseEmployees.add(responseEmployee);
//        }
//        return responseEmployees;
    }

    @Override
    public ResponseEmployee addEmployee(RequestEmployee request) {
        Optional<EmployeeEntity> employeeEntityOptional = employeeRepo.findByEmail(request.getEmail ());

        if(!employeeEntityOptional.isPresent ()){
            EmployeeEntity employeeEntity = new EmployeeEntity (request);
            return new ResponseEmployee (employeeRepo.save (employeeEntity));
        }
        else{
            throw new PulseInsightEmployeeException (ErrorConstant.EMPLOYEE_ERROR);
        }
    }

    @Override
    public ResponseEmployee updateEmployee(UpdateEmployee updateEmployee) {
        Optional<EmployeeEntity> employeeEntityOptional = employeeRepo.findByEmail (updateEmployee.getEmail ());
        if(employeeEntityOptional.isPresent ()){
            boolean flag = false;
            EmployeeEntity employee = employeeEntityOptional.get ();
            if(updateEmployee.getDepartment () != null && !updateEmployee.getDepartment ().isEmpty ()){
                employee.setDepartment (updateEmployee.getDepartment ());
                flag = true;
            }
            if(updateEmployee.getCreatedAt () != null && updateEmployee.getCreatedAt().isAfter(employee.getCreatedAt())){
                 employee.setCreatedAt (updateEmployee.getCreatedAt ());
                 flag = true;
            }

            if(flag){
                return new ResponseEmployee (employeeRepo.save (employee));
            }
            else{
                return new ResponseEmployee (employee);
            }
        }
        else{
            throw new PulseInsightEmployeeException (ErrorConstant.EMPLOYEE_ERROR);
        }
    }

    @Override
    public void deleteEmployee(String email, String status) {
        Optional<EmployeeEntity> employeeEntityOptional = employeeRepo.findByEmail (email);

        if(employeeEntityOptional.isPresent ()){
            EmployeeEntity employee = employeeEntityOptional.get ();
            employee.setStatus (status);
            employeeRepo.save (employee);
        }
        else{
            throw new PulseInsightEmployeeException (ErrorConstant.EMPLOYEE_ERROR);
        }

    }
}

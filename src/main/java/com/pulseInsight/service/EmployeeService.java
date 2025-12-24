package com.pulseInsight.service;

import com.pi.nsight.dto.requestModel.RequestEmployee;
import com.pi.nsight.dto.responseModel.ResponseEmployee;
import com.pi.nsight.dto.updateModel.UpdateEmployee;

import java.util.List;

public interface EmployeeService {
    List<ResponseEmployee> getAllEmployee();

    ResponseEmployee addEmployee(RequestEmployee request);

    ResponseEmployee updateEmployee(UpdateEmployee updateEmployee);

    void deleteEmployee(String email, String status);
}

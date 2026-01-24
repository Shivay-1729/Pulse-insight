package com.pulseInsight.service;


import com.pulseInsight.dto.requestModel.RequestEmployee;
import com.pulseInsight.dto.responseModel.ResponseEmployee;
import com.pulseInsight.dto.updateModel.UpdateEmployee;

import java.util.List;

public interface EmployeeService {
    List<ResponseEmployee> getAllEmployee();

    ResponseEmployee addEmployee(RequestEmployee request);

    ResponseEmployee updateEmployee(UpdateEmployee updateEmployee);

    void deleteEmployee(String email, String status);
}

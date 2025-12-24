package com.pulseInsight.controller;


import com.pulseInsight.dto.requestModel.RequestEmployee;
import com.pulseInsight.dto.responseModel.ResponseEmployee;
import com.pulseInsight.dto.updateModel.UpdateEmployee;
import com.pulseInsight.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employee")
    public List<ResponseEmployee> getAllEmployee(){
        return service.getAllEmployee();
    }

    @PostMapping("/employee")
    public ResponseEntity<ResponseEmployee> createEmployee(@RequestBody RequestEmployee request){
        return ResponseEntity.ok (service.addEmployee(request));
    }

    @PutMapping("/employee")
    public ResponseEntity<ResponseEmployee> updateEmployee(@RequestBody UpdateEmployee updateEmployee){
        return ResponseEntity.ok(service.updateEmployee(updateEmployee));
    }

    @DeleteMapping("/employee")
    public void deleteEmployee(@RequestParam String email,@RequestParam String status){
        service.deleteEmployee(email,status);
    }
}

package com.pulseInsight.controller;


import com.pulseInsight.dto.requestModel.RequestEmployee;
import com.pulseInsight.dto.responseModel.ResponseEmployee;
import com.pulseInsight.dto.updateModel.UpdateEmployee;
import com.pulseInsight.service.EmployeeService;
import com.pulseInsight.vo.PulseResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("fetch")
    public ResponseEntity<PulseResponseDto> getAllEmployee(){
        return PulseResponseDto.success(service.getAllEmployee());
    }

    @PostMapping("create")
    public ResponseEntity<PulseResponseDto> createEmployee(@RequestBody RequestEmployee request){
        return PulseResponseDto.success(service.addEmployee(request));
    }

    @PutMapping("update")
    public ResponseEntity<PulseResponseDto> updateEmployee(@RequestBody UpdateEmployee updateEmployee){
        return PulseResponseDto.success(service.updateEmployee(updateEmployee));
    }

    @DeleteMapping("delete")
    public ResponseEntity<PulseResponseDto> deleteEmployee(@RequestParam String email,@RequestParam String status){

        service.deleteEmployee(email,status);
        return PulseResponseDto.success();
    }
}

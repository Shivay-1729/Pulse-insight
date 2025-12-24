package com.pulseInsight.controller;

import com.pulseInsight.dto.requestModel.PackageTestRequest;
import com.pulseInsight.dto.requestModel.RequestPackage;
import com.pulseInsight.dto.responseModel.ResponsePackage;
import com.pulseInsight.dto.updateModel.UpdatePackage;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.entity.TestEntity;
import com.pulseInsight.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PackageController {

    @Autowired
    private PackageService service;


    @GetMapping("/packages")
    public List<ResponsePackage> getAllPackage(){
        return service.getAllPackage();
    }


    @GetMapping("/packages/bookings")
    public ResponseEntity<Map<String,List<BookingEntity>>> getPackageBookings(@RequestParam Long id){
        return ResponseEntity.ok (service.getPackagesBookings(id));
    }
    @PostMapping("/package/test")
    public void createPackageTests(@RequestBody PackageTestRequest request){
        service.addPackageTest(request);
    }

    @PostMapping("/package/add")
    public ResponseEntity<ResponsePackage> createPackage(@RequestBody RequestPackage request){
        return ResponseEntity.ok(service.addPackage(request));
    }

    @PutMapping("/package/update")
    public ResponseEntity<ResponsePackage> updatePackage(@RequestBody UpdatePackage update){
        return ResponseEntity.ok(service.updatePackage(update));
    }

    @DeleteMapping("/package/delete")
    public void deletePackage(@RequestParam String name,@RequestParam String status){
        service.deletePackage(name,status);
    }

    @GetMapping("/package/")
    public ResponseEntity<Map<Long, List<TestEntity>>> getPackagesTests(){
        return ResponseEntity.ok (service.getTestsByPackage());
    }
}

package com.pulseInsight.service;

import com.pi.nsight.dto.requestModel.PackageTestRequest;
import com.pi.nsight.dto.requestModel.RequestPackage;
import com.pi.nsight.dto.responseModel.ResponsePackage;
import com.pi.nsight.dto.updateModel.UpdatePackage;
import com.pi.nsight.entity.BookingEntity;
import com.pi.nsight.entity.TestEntity;

import java.util.List;
import java.util.Map;

public interface PackageService {
    List<ResponsePackage> getAllPackage();

    ResponsePackage addPackage(RequestPackage request);

    ResponsePackage updatePackage(UpdatePackage update);

    void deletePackage(String name, String status);

    void addPackageTest(PackageTestRequest request);

    Map<String, List<BookingEntity>> getPackagesBookings(Long id);

    Map<Long, List<TestEntity>> getTestsByPackage();
}

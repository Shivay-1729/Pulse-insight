package com.pulseInsight.service;



import com.pulseInsight.dto.requestModel.PackageTestRequest;
import com.pulseInsight.dto.requestModel.RequestPackage;
import com.pulseInsight.dto.responseModel.ResponsePackage;
import com.pulseInsight.dto.updateModel.UpdatePackage;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.entity.TestEntity;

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

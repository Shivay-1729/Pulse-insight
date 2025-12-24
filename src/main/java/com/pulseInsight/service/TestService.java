package com.pulseInsight.service;

import com.pi.nsight.dto.requestModel.RequestTest;
import com.pi.nsight.dto.responseModel.ResponseTest;
import com.pi.nsight.dto.updateModel.UpdateTest;

import java.util.List;

public interface TestService {
    List<ResponseTest> getAllTest();

    ResponseTest addTest(RequestTest request);

    ResponseTest updateTest(UpdateTest updateTest);

    String deleteTest(String name, String status);
}

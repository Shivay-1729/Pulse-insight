package com.pulseInsight.service;



import com.pulseInsight.dto.requestModel.RequestTest;
import com.pulseInsight.dto.responseModel.ResponseTest;
import com.pulseInsight.dto.updateModel.UpdateTest;

import java.util.List;

public interface TestService {
    List<ResponseTest> getAllTest();

    ResponseTest addTest(RequestTest request);

    ResponseTest updateTest(UpdateTest updateTest);

    String deleteTest(String name, String status);
}

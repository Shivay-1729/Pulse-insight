package com.pulseInsight.service.impl;

import com.pulseInsight.dto.requestModel.RequestTest;
import com.pulseInsight.dto.responseModel.ResponseTest;
import com.pulseInsight.dto.updateModel.UpdateTest;
import com.pulseInsight.entity.TestEntity;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import com.pulseInsight.repository.TestRepository;
import com.pulseInsight.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TestServiceImpl implements TestService {

    @Autowired
    private TestRepository testRepo;


    @Override
    public List<ResponseTest> getAllTest() {
        List<TestEntity> tests = testRepo.findAll ();
        List<ResponseTest> responseTestList = new ArrayList<> ();

        for(TestEntity test:tests){
            ResponseTest responseTest = new ResponseTest (test);
            responseTestList.add (responseTest);
        }
        return responseTestList;
    }

    @Override
    public ResponseTest addTest(RequestTest request) {
        Optional<TestEntity> testEntityOptional = testRepo.findByName(request.getName ());

        if(!testEntityOptional.isPresent ()){
           TestEntity test = new TestEntity (request);
            TestEntity savedTest = testRepo.save (test);
            return new ResponseTest (savedTest);
        }
        else{
            throw  new PulseInsightException("100","Test is already Present");
        }

    }

    @Override
    public ResponseTest updateTest(UpdateTest updateTest) {
        Optional<TestEntity> testEntityOptional = testRepo.findByName (updateTest.getName ());

        if(testEntityOptional.isPresent ()){

            TestEntity test = testEntityOptional.get ();
            if(updateTest.getPrice () != null && updateTest.getPrice () >= 100){
                test.setPrice (updateTest.getPrice ());
                return new ResponseTest (testRepo.save (test));
            }
            else {
                return new ResponseTest (test);
            }
        }
        else{
            throw new PulseInsightException ("100","Test is not present");
        }
    }

    @Override
    public String deleteTest(String name, String status) {
        Optional<TestEntity> testEntityOptional = testRepo.findByName (name);
        if(testEntityOptional.isPresent ()){
            TestEntity testEntity = testEntityOptional.get ();
            testEntity.setStatus (status);
            testRepo.save (testEntity);
        }
        else{
            throw new PulseInsightException ("100","Test is not present");
        }
        return status;
    }
}

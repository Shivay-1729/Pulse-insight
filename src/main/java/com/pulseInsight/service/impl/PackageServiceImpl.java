package com.pulseInsight.service.impl;


import com.pulseInsight.dto.requestModel.PackageTestRequest;
import com.pulseInsight.dto.requestModel.RequestPackage;
import com.pulseInsight.dto.responseModel.ResponsePackage;
import com.pulseInsight.dto.updateModel.UpdatePackage;
import com.pulseInsight.entity.BookingEntity;
import com.pulseInsight.entity.PackageEntity;
import com.pulseInsight.entity.TestEntity;
import com.pulseInsight.exception.pulseexceptions.PulseInsightException;
import com.pulseInsight.repository.PackageRepository;
import com.pulseInsight.repository.TestRepository;
import com.pulseInsight.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PackageServiceImpl implements PackageService {

    @Autowired
    private PackageRepository packageRepo;

    @Autowired
    private TestRepository testRepo;
    @Override
    public List<ResponsePackage> getAllPackage() {
        List<PackageEntity> packages = packageRepo.findAll ();
        return packages.stream ()
                .map (ResponsePackage::new)
                .toList ();
//        List<ResponsePackage> responsePackages = new ArrayList<> ();
//
//        for(PackageEntity packageEntity:packages){
//            ResponsePackage responsePackage = new ResponsePackage (packageEntity);
//            responsePackages.add(responsePackage);
//        }
//         return responsePackages;
    }

    @Override
    public ResponsePackage addPackage(RequestPackage request) {
        Optional<PackageEntity> packageEntityOptional = packageRepo.findByName(request.getName ());
        if(packageEntityOptional.isEmpty ()){
            PackageEntity packageEntity = new PackageEntity (request);
            return new ResponsePackage (packageRepo.save (packageEntity));
        }
        else{
            throw new PulseInsightException("500","Package is Already Present");
        }
    }

    @Override
    public ResponsePackage updatePackage(UpdatePackage update) {
        Optional<PackageEntity> packageEntityOptional = packageRepo.findByName (update.getName ());

        if(packageEntityOptional.isPresent ()){
            PackageEntity packageEntity = packageEntityOptional.get ();

            if(update.getPrice () != null && update.getPrice () >= 1000){
                packageEntity.setPrice (update.getPrice ());
                return new ResponsePackage (packageRepo.save (packageEntity));
            }
            else{
                return new ResponsePackage (packageEntity);
            }
        }
        else {
            throw new PulseInsightException ("100","Package is not Found");
        }
    }

    @Override
    public void deletePackage(String name, String status) {
        Optional<PackageEntity> packageEntityOptional = packageRepo.findByName (name);

        packageEntityOptional.ifPresentOrElse (packageEntity -> packageEntity.setStatus (status),
                ()-> {throw new PulseInsightException ("100","Package is not Found");});

      //  if(packageEntityOptional.isPresent ())
//        if(packageEntityOptional.isPresent ()) {
//            PackageEntity packageEntity = packageEntityOptional.get ();
//            packageEntity.setStatus (status);
//            packageRepo.save (packageEntity);
//        }
//        else {
//            throw new PulseInsightException ("100","Package is not Found");
//        }
    }

    @Override
    public void addPackageTest(PackageTestRequest request) {
        Optional<PackageEntity> packageEntityOptional = packageRepo.findByName (request.getPackageName ());

        if (packageEntityOptional.isPresent ()) {
            PackageEntity packageEntity = packageEntityOptional.get ();
            List<TestEntity> testEntities = testRepo.findTestByName(request.getTests ());

           packageEntity.getTests ().addAll (testEntities);
            packageRepo.save (packageEntity);
        }
        else{
            throw new PulseInsightException ("100","Package is not Exist");
        }
    }

    @Override
    public Map<String, List<BookingEntity>> getPackagesBookings(Long id) {
        Optional<PackageEntity> packageEntityOptional = packageRepo.findById (id);
        Map<String,List<BookingEntity>> packageBookings = new HashMap<> ();
        packageEntityOptional
                .ifPresent (packageEntity -> packageBookings.put(packageEntity.getName (), packageEntity.getBookingEntities ()));


        return packageBookings;
    }

    @Override
    public Map<Long, List<TestEntity>> getTestsByPackage() {
        List<PackageEntity> packageEntities = packageRepo.findAll ();

        return packageEntities.stream ().collect (Collectors.toMap (PackageEntity::getId,PackageEntity::getTests));

    }
}

package com.pulseInsight.repository;


import com.pulseInsight.entity.PackageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PackageRepository extends JpaRepository<PackageEntity,Long> {
    Optional<PackageEntity> findByName(String name);
}

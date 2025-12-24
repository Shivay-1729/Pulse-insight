package com.pulseInsight.repository;


import com.pulseInsight.entity.TestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TestRepository extends JpaRepository<TestEntity,Long> {
    Optional<TestEntity> findByName(String name);

    @Query("Select t FROM TestEntity t WHERE t.name IN :tests")
    List<TestEntity> findTestByName(@Param ("tests") List<String> tests);
}

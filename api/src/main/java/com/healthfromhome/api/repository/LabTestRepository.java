package com.healthfromhome.api.repository;

import com.healthfromhome.api.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabTestRepository extends JpaRepository<LabTest, Long> {

    List<LabTest> findByPatientId(Long patientId);
    List<LabTest> findByStatus(String status);

}
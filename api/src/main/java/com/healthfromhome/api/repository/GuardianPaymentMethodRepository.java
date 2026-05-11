package com.healthfromhome.api.repository;

import com.healthfromhome.api.entity.GuardianPaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuardianPaymentMethodRepository extends JpaRepository<GuardianPaymentMethod, Long> {

    List<GuardianPaymentMethod> findByGuardianId(Long guardianId);
    List<GuardianPaymentMethod> findByGuardianIdAndIsActiveTrue(Long guardianId);

}
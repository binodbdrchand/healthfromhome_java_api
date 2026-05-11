package com.healthfromhome.api.repository;

import com.healthfromhome.api.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByBillingId(Long billingId);
    List<Payment> findByGuardianId(Long guardianId);

}

package com.healthfromhome.api.repository;

import com.healthfromhome.api.entity.GuardianProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GuardianProfileRepository extends JpaRepository<GuardianProfile, Long> {

    Optional<GuardianProfile> findByUserId(Long userId);

}
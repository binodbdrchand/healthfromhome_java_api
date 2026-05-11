package com.healthfromhome.api.repository;

import com.healthfromhome.api.entity.NurseProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NurseProfileRepository extends JpaRepository<NurseProfile, Long> {

    Optional<NurseProfile> findByUserId(Long userId);

}
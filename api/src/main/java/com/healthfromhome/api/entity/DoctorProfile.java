package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "doctor_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class DoctorProfile extends AuditableEntity<Long> {

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String specialty;
    private String qualification;

    @Column(name = "license_number", unique = true)
    private String licenseNumber;

    @Column(name = "years_experience")
    private Integer yearsExperience;

}

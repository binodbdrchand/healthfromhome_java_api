package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import com.healthfromhome.api.entity.base.SoftDeletableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Patient extends AuditableEntity<Long> {

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @ManyToOne
    @JoinColumn(name = "guardian_id")
    private User guardian;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "blood_type", length = 5)
    private String bloodType;

    private String address;

    @Column(name = "emergency_contact", length = 20)
    private String emergencyContact;

    @ManyToOne
    @JoinColumn(name = "insurance_provider_id")
    private InsuranceProvider insuranceProvider;

    @Column(name = "policy_number")
    private String policyNumber;

    public enum Gender { MALE, FEMALE, OTHER }

}
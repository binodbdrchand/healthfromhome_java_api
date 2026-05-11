package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import com.healthfromhome.api.entity.base.SoftDeletableEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prescriptions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Prescription extends AuditableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "medical_record_id", nullable = false)
    private MedicalRecord medicalRecord;

    @Column(nullable = false, length = 100)
    private String medication;

    @Column(nullable = false, length = 50)
    private String dosage;

    private Integer quantity;
    private Integer refills;
    private String duration;

}

package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import com.healthfromhome.api.entity.base.SoftDeletableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "medical_records")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MedicalRecord extends AuditableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private User doctor;

    @Column(nullable = false)
    private LocalDate date;

    private String diagnosis;
    private String treatment;
    private String notes;
    private String testResults;
    private String attachments;

}

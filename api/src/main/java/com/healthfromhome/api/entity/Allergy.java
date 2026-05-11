package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "allergies")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Allergy extends AuditableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false, length = 100)
    private String allergen;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    private String notes;

    public enum Severity { Mild, Moderate, Severe }

}

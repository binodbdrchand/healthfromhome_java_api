package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.SoftDeletableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "admissions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Admission extends SoftDeletableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private User doctor;

    @Column(name = "admission_date", nullable = false)
    private LocalDateTime admissionDate;

    private LocalDateTime dischargeDate;

    @Enumerated(EnumType.STRING)
    private Status status = Status.Admitted;

    private String notes;

    public enum Status { Admitted, Discharged, Transferred }

}

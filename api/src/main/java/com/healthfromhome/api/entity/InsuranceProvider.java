package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "insurance_providers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class InsuranceProvider extends AuditableEntity<Long> {

    @Column(nullable = false, unique = true)
    private String name;

    private String contactPhone;
    private String contactEmail;
    private String website;

}

package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "guardian_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class GuardianProfile extends AuditableEntity<Long> {

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String address;

    @Column(name = "payment_method")
    private String paymentMethod;

}

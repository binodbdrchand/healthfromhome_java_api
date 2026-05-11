package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "guardian_payment_methods")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class GuardianPaymentMethod extends AuditableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "guardian_id", nullable = false)
    private User guardian;

    @Column(name = "provider", nullable = false, length = 50)
    private String provider;

    @Column(name = "payment_method_id", nullable = false, length = 100)
    private String paymentMethodId;

    @Column(name = "customer_id", length = 100)
    private String customerId;

    @Column(length = 20)
    private String brand;

    @Column(name = "last_four", length = 4)
    private String lastFour;

    @Column(name = "exp_month")
    private Integer expMonth;

    @Column(name = "exp_year")
    private Integer expYear;

    private boolean isDefault = false;
    private boolean isActive = true;

}

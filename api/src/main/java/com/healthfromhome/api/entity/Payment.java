package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import com.healthfromhome.api.entity.base.SoftDeletableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Payment extends AuditableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "billing_id", nullable = false)
    private Billing billing;

    @ManyToOne
    @JoinColumn(name = "guardian_id", nullable = false)
    private User guardian;

    @ManyToOne
    @JoinColumn(name = "payment_method_id")
    private GuardianPaymentMethod paymentMethod;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "payment_date", nullable = false)
    private LocalDate paymentDate;

    private String method;

    @Column(name = "transaction_id", length = 100)
    private String transactionId;

}

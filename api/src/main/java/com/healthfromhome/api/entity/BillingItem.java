package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "billing_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BillingItem extends AuditableEntity<Long> {

    @ManyToOne
    @JoinColumn(name = "billing_id", nullable = false)
    private Billing billing;

    @Column(name = "service_name", nullable = false)
    private String serviceName;

    private Integer quantity = 1;

    @Column(name = "unit_price", precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total_price", precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @ManyToOne
    private Appointment appointment;

    @ManyToOne
    private LabTest labTest;

    @ManyToOne
    private Room room;

}

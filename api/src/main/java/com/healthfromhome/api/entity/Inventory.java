package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "inventory")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Inventory extends AuditableEntity<Long> {

    @Column(nullable = false, length = 100)
    private String itemName;

    private Integer quantity;

    @Column(precision = 10, scale = 2)
    private BigDecimal cost;

    private LocalDate expiryDate;

}

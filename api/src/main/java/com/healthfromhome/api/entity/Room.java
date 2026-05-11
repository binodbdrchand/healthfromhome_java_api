package com.healthfromhome.api.entity;

import com.healthfromhome.api.entity.base.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rooms")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Room extends AuditableEntity<Long> {

    @Column(nullable = false, length = 50)
    private String roomNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    private Integer capacity;

    @Enumerated(EnumType.STRING)
    private Availability availability = Availability.Available;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public enum Type { Deluxe, Private, General, ICU }
    public enum Availability { Available, Occupied, Maintenance }

}

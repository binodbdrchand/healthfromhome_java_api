package com.healthfromhome.api.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@MappedSuperclass
@FilterDef(
        name = "deletedFilter",
        parameters = @ParamDef(name = "isDeleted", type = Boolean.class)
)
@Filter(name = "deletedFilter", condition = "deleted = :isDeleted")
@Getter @Setter
public abstract class SoftDeletableEntity<T> extends AuditableEntity<T> {

    @Column(name = "deleted", nullable = false)
    private boolean deleted = false;

}

package com.healthfromhome.api.config;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

/**
 * Global Soft-Delete Filter Configuration
 *
 * Purpose:
 * This class enables Hibernate's soft-delete filter globally across the entire application.
 * All entities that extend SoftDeletableEntity have the @Filter annotation defined:
 *   @Filter(name = "deletedFilter", condition = "deleted = :isDeleted")
 *
 * When this filter is enabled with parameter isDeleted = false,
 * Hibernate automatically adds "WHERE deleted = false" to EVERY query
 * for those entities — meaning deleted records are completely hidden from
 * findAll(), findById(), custom queries, etc.
 *
 * This provides true soft-delete behavior without having to remember
 * to add .deleted = false in every repository method.
 *
 * How it works:
 * - @Component: Spring manages this bean
 * - @PersistenceContext: Injects the JPA EntityManager
 * - @PostConstruct: Runs once after bean creation (app startup)
 * - entityManager.unwrap(Session.class): Gets the underlying Hibernate Session
 * - enableFilter("deletedFilter"): Activates the filter defined in SoftDeletableEntity
 * - setParameter("isDeleted", false): Tells Hibernate to exclude rows where deleted = true
 *
 * Result:
 * - All queries on Patient, Appointment, Visit, Billing, etc. automatically exclude deleted records
 * - No changes needed in repositories or services
 * - To see deleted records (e.g., admin feature), temporarily disable the filter in a specific service method
 */
@Component
public class SoftDeleteConfig {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Enables the soft-delete filter on application startup.
     * This runs once when the application context is fully initialized.
     */
    @PostConstruct
    public void enableSoftDeleteFilter() {

        entityManager
                .unwrap(Session.class)                       // Get Hibernate Session from JPA EntityManager
                .enableFilter("deletedFilter")            // Activate the filter by name (defined in SoftDeletableEntity)
                .setParameter("isDeleted", false);     // Hide records where deleted = true

    }

}
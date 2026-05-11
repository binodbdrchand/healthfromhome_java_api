-- ======================== V1: FULL INITIAL SCHEMA (2025-12-31) ========================
-- PostgreSQL DDL for Hospital Management System
-- Includes auditing + soft-delete support from day 1

CREATE TABLE departments
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    created_at  TIMESTAMP WITHOUT TIME ZONE,
    updated_at  TIMESTAMP WITHOUT TIME ZONE,
    created_by  BIGINT,
    updated_by  BIGINT
);

CREATE TABLE users
(
    id            BIGSERIAL PRIMARY KEY,
    username      VARCHAR(50)          NOT NULL UNIQUE,
    email         VARCHAR(100)         NOT NULL UNIQUE,
    password_hash VARCHAR(255)         NOT NULL,
    role          VARCHAR(20)          NOT NULL CHECK (role IN
                                                       ('Admin', 'Guardian', 'Doctor', 'Nurse', 'Staff', 'Receptionist',
                                                        'Patient')),
    first_name    VARCHAR(50),
    last_name     VARCHAR(50),
    phone         VARCHAR(20),
    department_id BIGINT,
    is_active     BOOLEAN DEFAULT TRUE NOT NULL,
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    created_by    BIGINT,
    updated_by    BIGINT,
    CONSTRAINT fk_users_department FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL
);

CREATE TABLE guardian_profiles
(
    id             BIGSERIAL PRIMARY KEY,
    user_id        BIGINT NOT NULL UNIQUE,
    address        TEXT,
    payment_method VARCHAR(100),
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    created_by     BIGINT,
    updated_by     BIGINT,
    CONSTRAINT fk_guardian_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE doctor_profiles
(
    id               BIGSERIAL PRIMARY KEY,
    user_id          BIGINT NOT NULL UNIQUE,
    specialty        VARCHAR(255),
    qualification    VARCHAR(255),
    license_number   VARCHAR(100) UNIQUE,
    years_experience INTEGER,
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    created_by       BIGINT,
    updated_by       BIGINT,
    CONSTRAINT fk_doctor_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE nurse_profiles
(
    id            BIGSERIAL PRIMARY KEY,
    user_id       BIGINT NOT NULL UNIQUE,
    certification VARCHAR(255),
    shift         VARCHAR(50),
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    created_by    BIGINT,
    updated_by    BIGINT,
    CONSTRAINT fk_nurse_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE staff_profiles
(
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT NOT NULL UNIQUE,
    job_title  VARCHAR(100),
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE,
    created_by BIGINT,
    updated_by BIGINT,
    CONSTRAINT fk_staff_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE insurance_providers
(
    id            BIGSERIAL PRIMARY KEY,
    name          VARCHAR(255) NOT NULL UNIQUE,
    contact_phone VARCHAR(50),
    contact_email VARCHAR(100),
    website       VARCHAR(255),
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    created_by    BIGINT,
    updated_by    BIGINT
);

CREATE TABLE patients
(
    id                    BIGSERIAL PRIMARY KEY,
    user_id               BIGINT UNIQUE,
    guardian_id           BIGINT,
    first_name            VARCHAR(50)           NOT NULL,
    last_name             VARCHAR(50)           NOT NULL,
    date_of_birth         DATE                  NOT NULL,
    age                   INTEGER,
    gender                VARCHAR(10) CHECK (gender IN ('Male', 'Female', 'Other')),
    blood_type            VARCHAR(5),
    address               TEXT,
    emergency_contact     VARCHAR(20),
    insurance_provider_id BIGINT,
    policy_number         VARCHAR(100),
    created_at            TIMESTAMP WITHOUT TIME ZONE,
    updated_at            TIMESTAMP WITHOUT TIME ZONE,
    created_by            BIGINT,
    updated_by            BIGINT,
    deleted               BOOLEAN DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_patient_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_patient_guardian FOREIGN KEY (guardian_id) REFERENCES users (id) ON DELETE SET NULL,
    CONSTRAINT fk_patient_insurance FOREIGN KEY (insurance_provider_id) REFERENCES insurance_providers (id) ON DELETE SET NULL
);

CREATE TABLE rooms
(
    id            BIGSERIAL PRIMARY KEY,
    room_number   VARCHAR(50) NOT NULL,
    type          VARCHAR(20) NOT NULL CHECK (type IN ('Deluxe', 'Private', 'General', 'ICU')),
    capacity      INTEGER,
    availability  VARCHAR(20) DEFAULT 'Available' CHECK (availability IN ('Available', 'Occupied', 'Maintenance')),
    department_id BIGINT,
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    created_by    BIGINT,
    updated_by    BIGINT,
    CONSTRAINT fk_room_department FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL
);

CREATE TABLE appointments
(
    id            BIGSERIAL PRIMARY KEY,
    patient_id    BIGINT                    NOT NULL,
    doctor_id     BIGINT,
    department_id BIGINT,
    date_time     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    status        VARCHAR(20) DEFAULT 'Scheduled' CHECK (status IN ('Scheduled', 'Completed', 'Cancelled', 'NoShow')),
    notes         TEXT,
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    created_by    BIGINT,
    updated_by    BIGINT,
    deleted       BOOLEAN     DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patients (id) ON DELETE CASCADE,
    CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES users (id) ON DELETE SET NULL,
    CONSTRAINT fk_appointment_department FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE SET NULL
);

CREATE TABLE admissions
(
    id             BIGSERIAL PRIMARY KEY,
    patient_id     BIGINT                    NOT NULL,
    room_id        BIGINT,
    doctor_id      BIGINT,
    admission_date TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    discharge_date TIMESTAMP WITHOUT TIME ZONE,
    status         VARCHAR(20) DEFAULT 'Admitted' CHECK (status IN ('Admitted', 'Discharged', 'Transferred')),
    notes          TEXT,
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    created_by     BIGINT,
    updated_by     BIGINT,
    deleted        BOOLEAN     DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_admission_patient FOREIGN KEY (patient_id) REFERENCES patients (id) ON DELETE CASCADE,
    CONSTRAINT fk_admission_room FOREIGN KEY (room_id) REFERENCES rooms (id) ON DELETE SET NULL,
    CONSTRAINT fk_admission_doctor FOREIGN KEY (doctor_id) REFERENCES users (id) ON DELETE SET NULL
);

CREATE TABLE visits
(
    id              BIGSERIAL PRIMARY KEY,
    patient_id      BIGINT                    NOT NULL,
    appointment_id  BIGINT,
    admission_id    BIGINT,
    doctor_id       BIGINT,
    visit_date      TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    type            VARCHAR(20) DEFAULT 'OUTPATIENT' CHECK (type IN ('OUTPATIENT', 'INPATIENT', 'EMERGENCY', 'FOLLOW_UP')),
    status          VARCHAR(20) DEFAULT 'ONGOING' CHECK (status IN ('ONGOING', 'COMPLETED', 'CANCELLED')),
    chief_complaint TEXT,
    created_at      TIMESTAMP WITHOUT TIME ZONE,
    updated_at      TIMESTAMP WITHOUT TIME ZONE,
    created_by      BIGINT,
    updated_by      BIGINT,
    deleted         BOOLEAN     DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_visit_patient FOREIGN KEY (patient_id) REFERENCES patients (id) ON DELETE CASCADE,
    CONSTRAINT fk_visit_appointment FOREIGN KEY (appointment_id) REFERENCES appointments (id) ON DELETE SET NULL,
    CONSTRAINT fk_visit_admission FOREIGN KEY (admission_id) REFERENCES admissions (id) ON DELETE SET NULL,
    CONSTRAINT fk_visit_doctor FOREIGN KEY (doctor_id) REFERENCES users (id) ON DELETE SET NULL
);

CREATE TABLE medical_records
(
    id           BIGSERIAL PRIMARY KEY,
    visit_id     BIGINT                NOT NULL,
    doctor_id    BIGINT,
    date         DATE                  NOT NULL,
    diagnosis    TEXT,
    treatment    TEXT,
    notes        TEXT,
    test_results TEXT,
    attachments  TEXT,
    created_at   TIMESTAMP WITHOUT TIME ZONE,
    updated_at   TIMESTAMP WITHOUT TIME ZONE,
    created_by   BIGINT,
    updated_by   BIGINT,
    deleted      BOOLEAN DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_medical_record_visit FOREIGN KEY (visit_id) REFERENCES visits (id) ON DELETE CASCADE,
    CONSTRAINT fk_medical_record_doctor FOREIGN KEY (doctor_id) REFERENCES users (id) ON DELETE SET NULL
);

CREATE TABLE vital_signs
(
    id               BIGSERIAL PRIMARY KEY,
    visit_id         BIGINT NOT NULL,
    temperature      DOUBLE PRECISION,
    systolic_bp      INTEGER,
    diastolic_bp     INTEGER,
    heart_rate       INTEGER,
    respiratory_rate INTEGER,
    height           DOUBLE PRECISION,
    weight           DOUBLE PRECISION,
    bmi              DOUBLE PRECISION,
    recorded_at      TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    created_by       BIGINT,
    updated_by       BIGINT,
    CONSTRAINT fk_vital_signs_visit FOREIGN KEY (visit_id) REFERENCES visits (id) ON DELETE CASCADE
);

CREATE TABLE prescriptions
(
    id                BIGSERIAL PRIMARY KEY,
    medical_record_id BIGINT                NOT NULL,
    medication        VARCHAR(100)          NOT NULL,
    dosage            VARCHAR(50)           NOT NULL,
    quantity          INTEGER,
    refills           INTEGER,
    duration          VARCHAR(100),
    created_at        TIMESTAMP WITHOUT TIME ZONE,
    updated_at        TIMESTAMP WITHOUT TIME ZONE,
    created_by        BIGINT,
    updated_by        BIGINT,
    deleted           BOOLEAN DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_prescription_medical_record FOREIGN KEY (medical_record_id) REFERENCES medical_records (id) ON DELETE CASCADE
);

CREATE TABLE allergies
(
    id         BIGSERIAL PRIMARY KEY,
    patient_id BIGINT       NOT NULL,
    allergen   VARCHAR(100) NOT NULL,
    severity   VARCHAR(20) CHECK (severity IN ('Mild', 'Moderate', 'Severe')),
    notes      TEXT,
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE,
    created_by BIGINT,
    updated_by BIGINT,
    CONSTRAINT fk_allergy_patient FOREIGN KEY (patient_id) REFERENCES patients (id) ON DELETE CASCADE
);

CREATE TABLE lab_tests
(
    id                BIGSERIAL PRIMARY KEY,
    patient_id        BIGINT                    NOT NULL,
    medical_record_id BIGINT,
    technician_id     BIGINT,
    test_type         VARCHAR(100)              NOT NULL,
    result            TEXT,
    test_date         DATE                      NOT NULL,
    status            VARCHAR(20) DEFAULT 'Pending' CHECK (status IN ('Pending', 'Completed', 'Reviewed')),
    created_at        TIMESTAMP WITHOUT TIME ZONE,
    updated_at        TIMESTAMP WITHOUT TIME ZONE,
    created_by        BIGINT,
    updated_by        BIGINT,
    deleted           BOOLEAN     DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_lab_test_patient FOREIGN KEY (patient_id) REFERENCES patients (id) ON DELETE CASCADE,
    CONSTRAINT fk_lab_test_medical_record FOREIGN KEY (medical_record_id) REFERENCES medical_records (id) ON DELETE SET NULL,
    CONSTRAINT fk_lab_test_technician FOREIGN KEY (technician_id) REFERENCES users (id) ON DELETE SET NULL
);

CREATE TABLE inventory
(
    id          BIGSERIAL PRIMARY KEY,
    item_name   VARCHAR(100) NOT NULL,
    quantity    INTEGER,
    cost        NUMERIC(10, 2),
    expiry_date DATE,
    created_at  TIMESTAMP WITHOUT TIME ZONE,
    updated_at  TIMESTAMP WITHOUT TIME ZONE,
    created_by  BIGINT,
    updated_by  BIGINT
);

CREATE TABLE guardian_payment_methods
(
    id                BIGSERIAL PRIMARY KEY,
    guardian_id       BIGINT       NOT NULL,
    provider          VARCHAR(50)  NOT NULL,
    payment_method_id VARCHAR(100) NOT NULL,
    customer_id       VARCHAR(100),
    brand             VARCHAR(20),
    last_four         VARCHAR(4),
    exp_month         INTEGER,
    exp_year          INTEGER,
    is_default        BOOLEAN DEFAULT FALSE,
    is_active         BOOLEAN DEFAULT TRUE,
    created_at        TIMESTAMP WITHOUT TIME ZONE,
    updated_at        TIMESTAMP WITHOUT TIME ZONE,
    created_by        BIGINT,
    updated_by        BIGINT,
    CONSTRAINT fk_payment_method_guardian FOREIGN KEY (guardian_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE promotions
(
    id                      BIGSERIAL PRIMARY KEY,
    code                    VARCHAR(50)           NOT NULL UNIQUE,
    name                    VARCHAR(255),
    description             TEXT,
    discount_type           VARCHAR(20)           NOT NULL CHECK (discount_type IN ('PERCENTAGE', 'FIXED_AMOUNT')),
    discount_value          NUMERIC(10, 2)        NOT NULL,
    max_discount_amount     NUMERIC(10, 2),
    minimum_amount_required NUMERIC(10, 2),
    valid_from              TIMESTAMP WITHOUT TIME ZONE,
    valid_until             TIMESTAMP WITHOUT TIME ZONE,
    usage_limit             INTEGER,
    used_count              INTEGER DEFAULT 0,
    is_active               BOOLEAN DEFAULT TRUE  NOT NULL,
    created_at              TIMESTAMP WITHOUT TIME ZONE,
    updated_at              TIMESTAMP WITHOUT TIME ZONE,
    created_by              BIGINT,
    updated_by              BIGINT,
    deleted                 BOOLEAN DEFAULT FALSE NOT NULL
);

CREATE TABLE billings
(
    id              BIGSERIAL PRIMARY KEY,
    patient_id      BIGINT                       NOT NULL,
    amount          NUMERIC(10, 2)               NOT NULL,
    description     TEXT,
    claim_status    VARCHAR(20) CHECK (claim_status IN ('Pending', 'Approved', 'Denied')),
    status          VARCHAR(20)    DEFAULT 'Pending' CHECK (status IN ('Pending', 'Paid', 'Overdue')),
    due_date        DATE                         NOT NULL,
    promotion_id    BIGINT,
    discount_amount NUMERIC(10, 2) DEFAULT 0,
    created_at      TIMESTAMP WITHOUT TIME ZONE,
    updated_at      TIMESTAMP WITHOUT TIME ZONE,
    created_by      BIGINT,
    updated_by      BIGINT,
    deleted         BOOLEAN        DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_billing_patient FOREIGN KEY (patient_id) REFERENCES patients (id) ON DELETE CASCADE,
    CONSTRAINT fk_billing_promotion FOREIGN KEY (promotion_id) REFERENCES promotions (id) ON DELETE SET NULL
);

CREATE TABLE billing_items
(
    id             BIGSERIAL PRIMARY KEY,
    billing_id     BIGINT       NOT NULL,
    service_name   VARCHAR(255) NOT NULL,
    quantity       INTEGER DEFAULT 1,
    unit_price     NUMERIC(10, 2),
    total_price    NUMERIC(10, 2),
    appointment_id BIGINT,
    lab_test_id    BIGINT,
    room_id        BIGINT,
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    created_by     BIGINT,
    updated_by     BIGINT,
    CONSTRAINT fk_billing_item_billing FOREIGN KEY (billing_id) REFERENCES billings (id) ON DELETE CASCADE,
    CONSTRAINT fk_billing_item_appointment FOREIGN KEY (appointment_id) REFERENCES appointments (id) ON DELETE SET NULL,
    CONSTRAINT fk_billing_item_lab_test FOREIGN KEY (lab_test_id) REFERENCES lab_tests (id) ON DELETE SET NULL,
    CONSTRAINT fk_billing_item_room FOREIGN KEY (room_id) REFERENCES rooms (id) ON DELETE SET NULL
);

CREATE TABLE payments
(
    id                BIGSERIAL PRIMARY KEY,
    billing_id        BIGINT                NOT NULL,
    guardian_id       BIGINT                NOT NULL,
    payment_method_id BIGINT,
    amount            NUMERIC(10, 2)        NOT NULL,
    payment_date      DATE                  NOT NULL,
    method            VARCHAR(50),
    transaction_id    VARCHAR(100),
    created_at        TIMESTAMP WITHOUT TIME ZONE,
    updated_at        TIMESTAMP WITHOUT TIME ZONE,
    created_by        BIGINT,
    updated_by        BIGINT,
    deleted           BOOLEAN DEFAULT FALSE NOT NULL,
    CONSTRAINT fk_payment_billing FOREIGN KEY (billing_id) REFERENCES billings (id) ON DELETE CASCADE,
    CONSTRAINT fk_payment_guardian FOREIGN KEY (guardian_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_payment_method FOREIGN KEY (payment_method_id) REFERENCES guardian_payment_methods (id) ON DELETE SET NULL
);

-- Useful indexes
CREATE INDEX idx_users_role ON users (role);
CREATE INDEX idx_patients_deleted ON patients (deleted);
CREATE INDEX idx_appointments_deleted ON appointments (deleted);
CREATE INDEX idx_billings_deleted ON billings (deleted);
CREATE INDEX idx_promotions_code ON promotions (code);
CREATE INDEX idx_promotions_active_dates ON promotions (is_active, valid_from, valid_until);

-- End of initial schema
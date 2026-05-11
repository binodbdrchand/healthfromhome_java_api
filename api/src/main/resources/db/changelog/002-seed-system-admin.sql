-- Liquibase Changelog: 002-seed-system-admin.sql
-- Seed ONLY the true System Administrator
-- Username: admin
-- Password: admin (BCrypt hash with strength 10)
-- Role: Admin → full system privileges
-- No department assigned (system-level user)

INSERT INTO users (
    username,
    email,
    password_hash,
    role,
    first_name,
    last_name,
    phone,
    department_id,
    is_active,
    created_at,
    updated_at
)
VALUES
    (
        'admin',
        'admin@hospital.com',
        '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.',  -- BCrypt hash for "admin"
        'Admin',
        'System',
        'Administrator',
        '0000000000',
        NULL,                    -- No department — true system-level user
        true,
        NOW(),
        NOW()
    )
ON CONFLICT (username) DO NOTHING;
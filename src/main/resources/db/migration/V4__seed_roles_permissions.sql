INSERT INTO roles (name, description)
VALUES
('USER', 'Default application user'),
('ADMIN', 'System administrator');

INSERT INTO permissions (name, description)
VALUES
('USER_READ', 'Read user information'),
('USER_CREATE', 'Create users'),
('USER_UPDATE', 'Update users'),
('USER_DELETE', 'Delete users'),

('ROLE_ASSIGN', 'Assign roles'),

('APIKEY_CREATE', 'Create API keys'),
('APIKEY_DELETE', 'Delete API keys'),

('AUDIT_READ', 'View audit logs');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
JOIN permissions p ON TRUE
WHERE r.name = 'ADMIN';

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
JOIN permissions p
    ON p.name IN (
        'APIKEY_CREATE'
    )
WHERE r.name = 'USER';
INSERT
IGNORE INTO `membership_plans` (display_name, code, is_active, created_at, created_by, updated_at, updated_by)
VALUES ('Premium', 'PREMIUM-001', true, now(), 'system', now(), 'system'),
       ('Gold', 'GOLD-001', true, now(), 'system', now(), 'system'),
       ('Silver', 'SILVER-001', true, now(), 'system', now(), 'system');

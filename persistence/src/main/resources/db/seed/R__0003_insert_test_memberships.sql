INSERT INTO `memberships` (member_id, plan_id, status, starts_at, expires_at, created_at, created_by, updated_at, updated_by)
SELECT m.id, p.id, fixture.status, fixture.starts_at, fixture.expires_at, UTC_TIMESTAMP(), 'system', UTC_TIMESTAMP(), 'system'
FROM (
    SELECT '9827316' AS user_id, 'PREMIUM-001' AS plan_code, 'ACTIVE' AS status,
           UTC_TIMESTAMP() - INTERVAL 7 DAY AS starts_at,
           UTC_TIMESTAMP() + INTERVAL 30 DAY AS expires_at
    UNION ALL
    SELECT '123485', 'GOLD-001', 'EXPIRED',
           UTC_TIMESTAMP() - INTERVAL 60 DAY,
           UTC_TIMESTAMP() - INTERVAL 30 DAY
) AS fixture
JOIN `members` AS m ON m.user_id = fixture.user_id
JOIN `membership_plans` AS p ON p.code = fixture.plan_code
WHERE NOT EXISTS (
    SELECT 1
    FROM `memberships` AS existing
    WHERE existing.member_id = m.id
      AND existing.plan_id = p.id
);

CREATE TABLE IF NOT EXISTS `memberships`
(
    id                  BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT     PRIMARY KEY,
    member_id           BIGINT UNSIGNED     NOT NULL COMMENT 'member ID',
    plan_id             BIGINT UNSIGNED     NOT NULL COMMENT 'membership plan ID',
    status              VARCHAR(32)         NOT NULL COMMENT 'membership status',
    starts_at           DATETIME            NOT NULL COMMENT 'membership start date in UTC',
    expires_at          DATETIME            NOT NULL COMMENT 'membership expiration date in UTC',
    created_at          DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by          VARCHAR(30)         NOT NULL COMMENT 'creator',
    updated_at          DATETIME            NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by          VARCHAR(30)         NULL COMMENT 'updater'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX ix_mship_memberid ON memberships (member_id);
CREATE INDEX ix_mship_planid ON memberships (plan_id);

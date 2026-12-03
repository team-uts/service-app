CREATE TABLE IF NOT EXISTS `membership_plans`
(
    id                  BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT     PRIMARY KEY,
    display_name        VARCHAR(100)        NOT NULL COMMENT 'membership plan display name',
    code                VARCHAR(50)         NOT NULL COMMENT 'membership plan code',
    is_active           BOOLEAN             NOT NULL COMMENT 'is active (true, false)',
    description         VARCHAR(500)        NULL COMMENT 'membership plan description',
    created_at          DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by          VARCHAR(30)         NOT NULL COMMENT 'creator',
    updated_at          DATETIME            NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by          VARCHAR(30)         NULL COMMENT 'updater'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE UNIQUE INDEX uk_mshipp_code ON membership_plans (code);

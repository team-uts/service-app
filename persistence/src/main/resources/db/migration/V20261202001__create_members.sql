CREATE TABLE IF NOT EXISTS `members`
(
    id                  BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT     PRIMARY KEY,
    user_id             VARCHAR(40)         NOT NULL COMMENT 'member unique user ID',
    username            VARCHAR(40)         NOT NULL COMMENT 'member username(nickname)',
    email               VARCHAR(254)        NULL COMMENT 'member email',
    status              VARCHAR(32)         NOT NULL COMMENT 'member status',
    role_type           VARCHAR(32)         NOT NULL COMMENT 'member role',
    created_at          DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by          VARCHAR(30)         NOT NULL COMMENT 'creator',
    updated_at          DATETIME            NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by          VARCHAR(30)         NULL COMMENT 'updater'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE UNIQUE INDEX uk_m_userid ON members (user_id);
CREATE INDEX ix_m_email ON members (email);

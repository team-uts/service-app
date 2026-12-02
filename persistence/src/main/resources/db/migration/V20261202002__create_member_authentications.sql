CREATE TABLE IF NOT EXISTS `member_authentications`
(
    id                      BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT     PRIMARY KEY,
    member_id               BIGINT UNSIGNED     NOT NULL COMMENT 'member ID',
    ext_user_id             VARCHAR(255)        NOT NULL COMMENT 'OAuth provider User ID',
    access_token            VARCHAR(1000)       NOT NULL COMMENT 'access token for app service',
    refresh_token           VARCHAR(1000)       NOT NULL COMMENT 'refresh token for app service',
    ext_access_token        VARCHAR(1000)       NOT NULL COMMENT 'access token for external OAuth provider',
    ext_refresh_token       VARCHAR(1000)       NOT NULL COMMENT 'refresh token for external OAuth provider',
    provider_type           VARCHAR(32)         NOT NULL COMMENT 'OAuth provider type',
    created_at              DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by              VARCHAR(30)         NOT NULL COMMENT 'creator',
    updated_at              DATETIME            NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by              VARCHAR(30)         NULL COMMENT 'updater'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE UNIQUE INDEX uk_ma_providertype_extuserid ON member_authentications (provider_type, ext_user_id);
CREATE INDEX ix_ma_memberid ON member_authentications (member_id);

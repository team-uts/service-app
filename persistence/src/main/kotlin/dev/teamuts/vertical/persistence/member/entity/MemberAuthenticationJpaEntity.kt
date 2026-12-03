package dev.teamuts.vertical.persistence.member.entity

import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_INDEX
import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_UNIQUE
import dev.teamuts.vertical.domain.member.constant.OAuthProviderType
import dev.teamuts.vertical.domain.member.model.MemberAuthentication
import dev.teamuts.vertical.persistence.common.entity.entity.BaseAuditableEntity
import jakarta.persistence.*

private const val TABLE_ABBR = "ma"

@Entity
@Table(
  catalog = "vertical",
  name = "member_authentications",
  uniqueConstraints =
    [
      UniqueConstraint(
        name = "${PREFIX_UNIQUE}_${TABLE_ABBR}_providertype_extuserid",
        columnNames = ["provider_type", "ext_user_id"],
      ),
    ],
  indexes =
    [
      Index(
        name = "${PREFIX_INDEX}_${TABLE_ABBR}_memberid",
        columnList = "member_id",
      ),
    ],
)
class MemberAuthenticationJpaEntity
protected constructor(
  memberId: Long,
  extUserId: String,
  accessToken: String,
  refreshToken: String,
  extAccessToken: String,
  extRefreshToken: String,
  providerType: OAuthProviderType,
) : BaseAuditableEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  var id: Long = 0L
    protected set

  @Column(name = "member_id", nullable = false, comment = "member ID")
  var memberId: Long = memberId
    protected set

  @Column(name = "ext_user_id", nullable = false, length = 255, comment = "OAuth provider User ID")
  var extUserId: String = extUserId
    protected set

  @Column(
    name = "access_token",
    nullable = false,
    length = 1000,
    comment = "access token for app service",
  )
  var accessToken: String = accessToken
    protected set

  @Column(
    name = "refresh_token",
    nullable = false,
    length = 1000,
    comment = "refresh token for app service",
  )
  var refreshToken: String = refreshToken
    protected set

  @Column(
    name = "ext_access_token",
    nullable = false,
    length = 1000,
    comment = "access token for external OAuth provider",
  )
  var extAccessToken: String = extAccessToken
    protected set

  @Column(
    name = "ext_refresh_token",
    nullable = false,
    length = 1000,
    comment = "refresh token for external OAuth provider",
  )
  var extRefreshToken: String = extRefreshToken
    protected set

  @Enumerated(EnumType.STRING)
  @Column(name = "provider_type", nullable = false, length = 32, comment = "OAuth provider type")
  var providerType: OAuthProviderType = providerType
    protected set

  companion object {
    fun of(model: MemberAuthentication): MemberAuthenticationJpaEntity =
      MemberAuthenticationJpaEntity(
        memberId = model.memberId,
        extUserId = model.extUserId,
        accessToken = model.accessToken,
        refreshToken = model.refreshToken,
        extAccessToken = model.extAccessToken,
        extRefreshToken = model.extRefreshToken,
        providerType = model.providerType,
      )
  }
}

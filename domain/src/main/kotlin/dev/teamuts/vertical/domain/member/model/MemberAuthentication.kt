package dev.teamuts.vertical.domain.member.model

import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.vertical.domain.member.constant.OAuthProviderType

@DomainModel
class MemberAuthentication
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val memberId: Long,
  val extUserId: String,
  val accessToken: String,
  val refreshToken: String,
  val extAccessToken: String,
  val extRefreshToken: String,
  val providerType: OAuthProviderType,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  companion object {
    fun fromDatabase(
      id: Long,
      memberId: Long,
      extUserId: String,
      accessToken: String,
      refreshToken: String,
      extAccessToken: String,
      extRefreshToken: String,
      providerType: OAuthProviderType,
    ): MemberAuthentication {
      return MemberAuthentication(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        memberId = memberId,
        extUserId = extUserId,
        accessToken = accessToken,
        refreshToken = refreshToken,
        extAccessToken = extAccessToken,
        extRefreshToken = extRefreshToken,
        providerType = providerType,
      )
    }
  }
}

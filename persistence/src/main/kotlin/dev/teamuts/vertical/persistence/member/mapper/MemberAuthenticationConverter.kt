package dev.teamuts.vertical.persistence.member.mapper

import dev.teamuts.vertical.domain.member.model.MemberAuthentication
import dev.teamuts.vertical.persistence.member.entity.MemberAuthenticationJpaEntity
import org.springframework.stereotype.Component

@Component
class MemberAuthenticationConverter {
  fun convertToJpaEntity(model: MemberAuthentication): MemberAuthenticationJpaEntity {
    return MemberAuthenticationJpaEntity.of(model)
  }

  fun convertToDomainModel(entity: MemberAuthenticationJpaEntity): MemberAuthentication {
    return MemberAuthentication.fromDatabase(
      id = entity.id,
      memberId = entity.memberId,
      extUserId = entity.extUserId,
      accessToken = entity.accessToken,
      refreshToken = entity.refreshToken,
      extAccessToken = entity.extAccessToken,
      extRefreshToken = entity.extRefreshToken,
      providerType = entity.providerType,
    )
  }
}
